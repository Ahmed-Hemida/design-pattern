package model;

public record Coupon(String code) {
    public Coupon {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Coupon code cannot be blank");
        }
    }
}
