package org.skypro.skyshop.product;

public class SimpleProduct extends Product {
    private int productPrice;

    public SimpleProduct(String productName, int productPrice) {
        super(productName);
        if (productPrice <= 0) {
            throw new IllegalArgumentException("Стоимость должна быть больше 0");
        } else {
            this.productPrice = productPrice;
        }
    }

    @Override
    public int getProductPrice() {
        return this.productPrice;
    }

    @Override
    public String toString() {
        return this.getProductName() + ": " + this.getProductPrice();
    }

    @Override
    public boolean isSpecial() {
        return false;
    }
}
