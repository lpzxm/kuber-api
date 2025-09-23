package sv.edu.udb.kuberapi.event;

import sv.edu.udb.kuberapi.model.Product;

public class ProductUpdatedEvent extends ProductEvent {
    public ProductUpdatedEvent(Product product) {
        super(product, "PRODUCT_UPDATED");
    }
}