package model;

public class Order {
    private int id;
    private int clientId;
    private int productId;
    private int quantity;

    public Order(int id, int clientId, int productId, int quantity) {
        this.id = id;
        this.clientId = clientId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setClientId(int clientId) {
        this.clientId = clientId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public int getId() {
        return id;
    }
    public int getClientId() {
        return clientId;
    }
    public int getProductId() {
        return productId;
    }
    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return productId * quantity;
    }
}
