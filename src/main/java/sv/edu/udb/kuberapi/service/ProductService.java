package sv.edu.udb.kuberapi.service;

import sv.edu.udb.kuberapi.model.Product;
import sv.edu.udb.kuberapi.repository.ProductRepository;
import sv.edu.udb.kuberapi.event.ProductCreatedEvent;
import sv.edu.udb.kuberapi.event.ProductUpdatedEvent;
import sv.edu.udb.kuberapi.event.ProductDeletedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductService {
    private final ProductRepository productRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public ProductService(ProductRepository productRepository,
                          ApplicationEventPublisher eventPublisher,
                          KafkaTemplate<String, Object> kafkaTemplate) {
        this.productRepository = productRepository;
        this.eventPublisher = eventPublisher;
        this.kafkaTemplate = kafkaTemplate;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product createProduct(Product product) {
        Product savedProduct = productRepository.save(product);

        // Publicar evento local
        eventPublisher.publishEvent(new ProductCreatedEvent(savedProduct));

        // Enviar evento a Kafka
        kafkaTemplate.send("product-events", new ProductCreatedEvent(savedProduct));

        return savedProduct;
    }

    public Optional<Product> updateProduct(Long id, Product productDetails) {
        return productRepository.findById(id).map(existingProduct -> {
            existingProduct.setName(productDetails.getName());
            existingProduct.setDescription(productDetails.getDescription());
            existingProduct.setPrice(productDetails.getPrice());
            existingProduct.setQuantity(productDetails.getQuantity());

            Product updatedProduct = productRepository.save(existingProduct);

            // Publicar evento local
            eventPublisher.publishEvent(new ProductUpdatedEvent(updatedProduct));

            // Enviar evento a Kafka
            kafkaTemplate.send("product-events", new ProductUpdatedEvent(updatedProduct));

            return updatedProduct;
        });
    }

    public boolean deleteProduct(Long id) {
        return productRepository.findById(id).map(product -> {
            productRepository.delete(product);

            // Publicar evento local
            eventPublisher.publishEvent(new ProductDeletedEvent(product));

            // Enviar evento a Kafka
            kafkaTemplate.send("product-events", new ProductDeletedEvent(product));

            return true;
        }).orElse(false);
    }
}
