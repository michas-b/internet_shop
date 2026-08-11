package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    private int productBasePrice;
    private int discountPercent;

    public DiscountedProduct(String productName, int productPrice, int discountPercent) {
        super(productName);
        if (productPrice <= 0) {
            throw new IllegalArgumentException("Базовая цена не может быть равной или меньше 0");
        } else if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Скидка должна быть в диапозоне от 0% до 100%");
        } else {
            this.productBasePrice = productPrice;
            this.discountPercent = discountPercent;
        }
    }

    @Override
    public int getProductPrice() {
        return (this.productBasePrice - ((this.productBasePrice / 100) * this.discountPercent));
    }

    public int getDiscountPercent() {
        return discountPercent;
    }

    public String toString() {
        return this.getProductName() + ": " + this.getProductPrice() + " (" + this.getDiscountPercent() + "%)";
    }

    @Override
    public boolean isSpecial() {
        return true;
    }
}
