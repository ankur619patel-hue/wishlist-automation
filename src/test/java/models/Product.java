package models;

import java.math.BigDecimal;

public class Product {

    private final String name;
    private final BigDecimal unitPrice;
    private final String productUrl;
    private int quantity = 1;

    public Product(String name, BigDecimal unitPrice, String productUrl) {
        this.name = name;
        this.unitPrice = unitPrice;
        this.productUrl = productUrl;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public String getProductUrl() {
        return productUrl;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getLineTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}