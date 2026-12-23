package model;

public record OrderItem(String productName, int quantity, double unitPrice) {
    public OrderItem {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be blank");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative");
        }
    }

    public double total() {
        return quantity * unitPrice;
    }
}
