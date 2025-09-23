package sv.edu.udb.kuberapi.event;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class ProductEventListener {

    @Async
    @KafkaListener(topics = "product-events", groupId = "product-group")
    public void handleProductEvent(ProductEvent event) {
        log.info("Received product event: {} - Product: {}",
                event.getEventType(), event.getProduct().getName());

        // Aquí puedes agregar lógica adicional como:
        // - Enviar notificaciones por email
        // - Actualizar sistemas externos
        // - Procesar en segundo plano
        // - Registrar en sistemas de analytics

        processEvent(event);
    }

    private void processEvent(ProductEvent event) {
        try {
            // Simular procesamiento asíncrono
            Thread.sleep(1000);
            log.info("Processed event for product: {}", event.getProduct().getName());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Event processing interrupted", e);
        }
    }
}