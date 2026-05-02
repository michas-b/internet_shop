package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

public class ProductBasket {
    private String accountName;
    private Product[] productList = new Product[5];
    private int countProduct = 0;

    public ProductBasket(String accountName) {
        if (accountName == null || accountName.isEmpty()) {
            throw new IllegalArgumentException("Имя пользователя не должно быть пустым");
        }
        this.accountName = accountName;
    }

    public void addProduct(Product product) {
        if (countProduct == productList.length) {
            System.out.println("Невозможно добавить продукт");
        } else {
            for (int i = 0; i <= this.productList.length - 1; i++) {
                if (this.productList[i] == null) {
                    this.productList[i] = product;
                    countProduct++;
                    break;
                }
            }
        }
    }

    public int getTotalPrice() {
        int totalPrice = 0;
        for (int i = 0; i <= this.productList.length - 1; i++) {
            if (this.productList[i] != null) {
                totalPrice += this.productList[i].getProductPrice();
            }
        }
        return totalPrice;
    }

    public void printBasket() {
        for (int i = 0; i <= this.productList.length - 1; i++) {
            if (this.productList[i] != null) {
                System.out.println(this.productList[i].getProductName() + ": " + this.productList[i].getProductPrice());
            }
        }

        if (this.countProduct == 0) {
            System.out.println("В корзине пусто");
        } else {
            System.out.println("Итого: " + this.getTotalPrice());
        }
    }

    public boolean searchProduct(String productName) {
        boolean result = false;
        for (int i = 0; i <= this.productList.length - 1; i++) {
            if (this.productList[i] != null) {
                if (this.productList[i].getProductName().equals(productName)) {
                    result = true;
                    break;
                }
            }
        }
        return result;
    }

    public void clearBasket() {
        for (int i = 0; i <= this.productList.length - 1; i++) {
            this.productList[i] = null;
            countProduct--;
        }
    }
}
