package sv.edu.udb.kuberapi.event;

import sv.edu.udb.kuberapi.model.Product;

public abstract class ProductEvent {
    private final Product product;
    private final String eventType;

    protected ProductEvent(Product product, String eventType) {
        this.product = product;
        this.eventType = eventType;
    }

    public Product getProduct() {
        return product;
    }

    public String getEventType() {
        return eventType;
    }
}