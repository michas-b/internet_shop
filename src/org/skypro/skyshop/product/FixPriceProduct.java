package org.skypro.skyshop.product;

public class FixPriceProduct extends Product {
    private static final int FIXED_PRICE_PRODUCT = 35;

    public FixPriceProduct(String productName) {
        super(productName);
    }

    @Override
    public int getProductPrice() {
        return FIXED_PRICE_PRODUCT;
    }

    @Override
    public String toString() {
        return super.getProductName() + " c фиксированной ценой: Фиксированная цена " + this.getProductPrice();
    }

    @Override
    public boolean isSpecial() {
        return true;
    }
}
