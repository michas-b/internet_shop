package org.skypro.skyshop.basket;


import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ProductBasket {
    private String accountName;
    private LinkedList<Product> productList = new LinkedList<>();
    private int countProduct = 0;

    public ProductBasket(String accountName) {
        if (accountName == null || accountName.isEmpty()) {
            throw new IllegalArgumentException("Имя пользователя не должно быть пустым");
        }
        this.accountName = accountName;
    }

    public void addProduct(Product product) {
        this.productList.add(product);
        this.countProduct++;
    }

    public int getTotalPrice() {
        int totalPrice = 0;
        for (Product product : this.productList) {
            product.getProductPrice();
            totalPrice += product.getProductPrice();
        }
        return totalPrice;
    }

    public void printBasket() {
        int countSpecialProduct = 0;
        for (Product product : this.productList) {
            if (product.getClass() == SimpleProduct.class) {
                SimpleProduct sP = (SimpleProduct) product;
                System.out.println(sP.toString());
            } else if (product.getClass() == DiscountedProduct.class) {
                DiscountedProduct dP = (DiscountedProduct) product;
                System.out.println(dP.toString());
            } else if (product.getClass() == FixPriceProduct.class) {
                FixPriceProduct fP = (FixPriceProduct) product;
                System.out.println(fP.toString());
            }
            if (product.isSpecial()) {
                countSpecialProduct++;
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
        for (Product product : this.productList) {
            if (product.getProductName().equals(productName)) {
                result = true;
                break;
            }
        }
        return result;
    }

    public List<Product> deleteProduct(String productName) {
        List<Product> deletedProducts = new LinkedList<>();
        Iterator<Product> iterator = productList.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getProductName().equals(productName)) {
                deletedProducts.add(product);
                iterator.remove();
            }
        }
        return deletedProducts;
    }

    public void clearBasket() {
        this.productList.clear();
        countProduct = 0;
    }
}
