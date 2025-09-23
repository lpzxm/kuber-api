package sv.edu.udb.kuberapi.event;

import sv.edu.udb.kuberapi.model.Product;

public class ProductCreatedEvent extends ProductEvent {
    public ProductCreatedEvent(Product product) {
        super(product, "PRODUCT_CREATED");
    }
}
