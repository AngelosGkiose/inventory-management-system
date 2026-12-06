package com.inventory.model;

import java.math.BigDecimal;
import java.time.Instant;

public class Product {

    private Long id;
    private String sku;
    private String name;
    private String description;
    private Category category;
    private BigDecimal purchasePrice;
    private BigDecimal sellingPrice;
    private int quantity;
    private int minimumStock;
    private boolean active;
    private final Instant createdAt;
    private Instant updatedAt;

    public Product(String sku,
                   String name,
                   String description,
                   Category category,
                   BigDecimal purchasePrice,
                   BigDecimal sellingPrice,
                   int minimumStock) {

        validateSku(sku);
        validateName(name);
        validateCategory(category);
        validatePrice(purchasePrice, "purchasePrice");
        validatePrice(sellingPrice, "sellingPrice");
        validateMinimumStock(minimumStock);

        this.sku = sku;
        this.name = name;
        this.description = description;
        this.category = category;
        this.purchasePrice = purchasePrice;
        this.sellingPrice = sellingPrice;
        this.minimumStock = minimumStock;

        this.quantity = 0;
        this.active = true;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    // Validation methods

    private void validateSku(String sku) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException(
                    "SKU cannot be null or blank"
            );
        }

        if (sku.length() > 50) {
            throw new IllegalArgumentException(
                    "SKU cannot exceed 50 characters"
            );
        }
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Name cannot be null or blank"
            );
        }

        if (name.length() > 150) {
            throw new IllegalArgumentException(
                    "Name cannot exceed 150 characters"
            );
        }
    }

    private void validateCategory(Category category) {
        if (category == null) {
            throw new IllegalArgumentException(
                    "Category cannot be null"
            );
        }
    }

    private void validatePrice(BigDecimal price, String fieldName) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be null or negative"
            );
        }
    }

    private void validateMinimumStock(int minimumStock) {
        if (minimumStock < 0) {
            throw new IllegalArgumentException(
                    "Minimum stock cannot be negative"
            );
        }
    }

    private void updateTimestamp() {
        this.updatedAt = Instant.now();
    }

    // Getters

    public Long getId() {
        return id;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    public BigDecimal getSellingPrice() {
        return sellingPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getMinimumStock() {
        return minimumStock;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    // Setters

    public void setId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "ID must be positive"
            );
        }

        if (this.id != null && !this.id.equals(id)) {
            throw new IllegalStateException(
                    "Product ID cannot be changed"
            );
        }

        this.id = id;
    }

    public void setSku(String sku) {
        validateSku(sku);
        this.sku = sku;
        updateTimestamp();
    }

    public void setName(String name) {
        validateName(name);
        this.name = name;
        updateTimestamp();
    }

    public void setDescription(String description) {
        this.description = description;
        updateTimestamp();
    }

    public void setCategory(Category category) {
        validateCategory(category);
        this.category = category;
        updateTimestamp();
    }

    public void setPurchasePrice(BigDecimal purchasePrice) {
        validatePrice(purchasePrice, "purchasePrice");
        this.purchasePrice = purchasePrice;
        updateTimestamp();
    }

    public void setSellingPrice(BigDecimal sellingPrice) {
        validatePrice(sellingPrice, "sellingPrice");
        this.sellingPrice = sellingPrice;
        updateTimestamp();
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException(
                    "Quantity cannot be negative"
            );
        }

        this.quantity = quantity;
        updateTimestamp();
    }

    public void setMinimumStock(int minimumStock) {
        validateMinimumStock(minimumStock);
        this.minimumStock = minimumStock;
        updateTimestamp();
    }

    public void setActive(boolean active) {
        this.active = active;
        updateTimestamp();
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", sku='" + sku + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", category=" + category +
                ", purchasePrice=" + purchasePrice +
                ", sellingPrice=" + sellingPrice +
                ", quantity=" + quantity +
                ", minimumStock=" + minimumStock +
                ", active=" + active +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}