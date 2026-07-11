package org.skypro.skyshop.basket;


import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;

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
        int countSpecialProduct = 0;

        for (int i = 0; i <= this.productList.length - 1; i++) {
            if (this.productList[i] != null) {
                if (productList[i].getClass() == SimpleProduct.class) {
                    SimpleProduct sP = (SimpleProduct) productList[i];
                    System.out.println(sP.toString());
                } else if (productList[i].getClass() == DiscountedProduct.class) {
                    DiscountedProduct dP = (DiscountedProduct) productList[i];
                    System.out.println(dP.toString());
                } else if (productList[i].getClass() == FixPriceProduct.class) {
                    FixPriceProduct fP = (FixPriceProduct) productList[i];
                    System.out.println(fP.toString());
                }

                if (productList[i].isSpecial()) {
                    countSpecialProduct++;
                }
            }
        }

        if (this.countProduct == 0) {
            System.out.println("В корзине пусто");
        } else {
            System.out.println("Итого: " + this.getTotalPrice());
            System.out.println("Специальных товаров: " + countSpecialProduct);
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
