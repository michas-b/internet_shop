package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    private int productBasePrice;
    private int discountPercent;

    public DiscountedProduct(String productName, int productPrice, int discountPercent) {
        super(productName);
        this.productBasePrice = productPrice;
        this.discountPercent = discountPercent;
    }

    @Override
    public int getProductPrice() {
        return (this.productBasePrice - ((this.productBasePrice / 100) * this.discountPercent));
    }

    public int getDiscountPercent() {
        return discountPercent;
    }

    public String toString() {
        return this.getProductName() + " со скидкой: " + this.getProductPrice() + " (" + this.getDiscountPercent() + "%)";
    }

    @Override
    public boolean isSpecial() {
        return true;
    }
}
