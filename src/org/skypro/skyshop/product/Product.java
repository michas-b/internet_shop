package org.skypro.skyshop.product;

public class Product {
    private final String productName;
    private final int productPrice;

    public Product(String productName, int productPrice) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть пустым");
        }
        if (productPrice < 0) {
            throw new IllegalArgumentException("Стоимость не может быть отрицательной");
        }
        this.productName = productName;
        this.productPrice = productPrice;
    }

    public String getProductName() {
        if (this.productName == null || this.productName.isBlank()) {
            return null;
        } else {
            return productName;
        }
    }

    public int getProductPrice() {
        return productPrice;
    }

}
