package sv.edu.udb.kuberapi.event;

import sv.edu.udb.kuberapi.model.Product;

public class ProductDeletedEvent extends ProductEvent {
    public ProductDeletedEvent(Product product) {
        super(product, "PRODUCT_DELETED");
    }
}
