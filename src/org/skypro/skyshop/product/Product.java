package org.skypro.skyshop.product;

public abstract class Product {
    private final String productName;


    public Product(String productName) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть пустым");
        }
        this.productName = productName;
    }

    public String getProductName() {
        if (this.productName == null || this.productName.isBlank()) {
            return null;
        } else {
            return productName;
        }
    }

    public abstract int getProductPrice();

    public abstract boolean isSpecial();

}
