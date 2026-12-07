package com.inventory.model;

import com.inventory.enums.MovementType;

import java.time.Instant;

public class StockMovement {
    private Long id;
    private final Product product;
    private final MovementType movementType;
    private final int quantity;
    private final int previousStock;
    private final int newStock;
    private final String reason;
    private final Instant createdAt;

    public StockMovement(Product product, MovementType movementType, int quantity, int previousStock, int newStock, String reason) {
        validateMovementType(movementType);
        validateReason(reason);
        validateProduct(product);
        validateNewStock(newStock);
        validatePreviousStock(previousStock);
        validateQuantity(quantity, movementType);
        validateStockConsistency(
                movementType, quantity, previousStock, newStock
        );
        this.product = product;
        this.movementType = movementType;
        this.quantity = quantity;
        this.previousStock = previousStock;
        this.newStock = newStock;
        this.reason = reason;
        this.createdAt = Instant.now();
    }
    private void validateStockConsistency(
            MovementType movementType,
            int quantity,
            int previousStock,
            int newStock) {

        long expectedStock = switch (movementType) {
            case IN, ADJUSTMENT -> (long) previousStock + quantity;
            case OUT -> (long) previousStock - quantity;
        };

        if (expectedStock != newStock) {
            throw new IllegalArgumentException(
                    "New stock is inconsistent with the stock movement"
            );
        }
    }
    public void setId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "ID must be positive"
            );
        }

        if (this.id != null && !this.id.equals(id)) {
            throw new IllegalStateException(
                    "StockMovement ID cannot be changed"
            );
        }

        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public MovementType getMovementType() {
        return movementType;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getPreviousStock() {
        return previousStock;
    }

    public int getNewStock() {
        return newStock;
    }

    public String getReason() {
        return reason;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    private void validateProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
    }

    private void validateMovementType(MovementType movementType) {
        if (movementType == null) {
            throw new IllegalArgumentException("Movement type cannot be null");
        }
    }

    private void validateQuantity(int quantity, MovementType movementType) {
        if (quantity == 0) {
            throw new IllegalArgumentException("Quantity cannot be zero");
        }
        if (movementType == MovementType.IN || movementType == MovementType.OUT) {
            if (quantity < 0) {
                throw new IllegalArgumentException("Quantity cannot be negative");
            }
        }
    }

    private void validatePreviousStock(int previousStock) {
        if (previousStock < 0) {
            throw new IllegalArgumentException("Previous stock cannot be negative");
        }
    }

    private void validateNewStock(int newStock) {
        if (newStock < 0) {
            throw new IllegalArgumentException("New stock cannot be negative");
        }
    }

    private void validateReason(String reason) {
        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("Reason cannot be null or empty");
        }
    }
    @Override
    public String toString() {
        return "StockMovement{" +
                "id=" + id +
                ", productId=" + product.getId() +
                ", movementType=" + movementType +
                ", quantity=" + quantity +
                ", previousStock=" + previousStock +
                ", newStock=" + newStock +
                ", reason='" + reason + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
