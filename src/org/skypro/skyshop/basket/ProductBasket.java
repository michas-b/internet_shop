package org.skypro.skyshop.basket;


import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;

import java.util.*;

public class ProductBasket {
    private String accountName;
    private final Map<String, LinkedList<Product>> productMap = new HashMap<String, LinkedList<Product>>();
    private int countProduct = 0;

    public ProductBasket(String accountName) {
        if (accountName == null || accountName.isEmpty()) {
            throw new IllegalArgumentException("Имя пользователя не должно быть пустым");
        } else {
            this.accountName = accountName;
        }
    }

    public void addProduct(Product product) {
        this.productMap.computeIfAbsent(product.getProductName(), k -> new LinkedList<>()).add(product);
        this.countProduct++;
    }

    public int getTotalPrice() {
        int totalPrice = 0;
        for (Map.Entry<String, LinkedList<Product>> allProducts : productMap.entrySet()) {
            for (Product product : allProducts.getValue()) {
                totalPrice += product.getProductPrice();
            }
        }
        return totalPrice;
    }

    public void printBasket() {
        int countSpecialProduct = 0;
        for (Map.Entry<String, LinkedList<Product>> allProducts : productMap.entrySet()) {
            for (Product product : allProducts.getValue()) {
                if (product.getClass() == SimpleProduct.class) {
                    SimpleProduct sP = (SimpleProduct) product;
                    System.out.println(sP);
                } else if (product.getClass() == DiscountedProduct.class) {
                    DiscountedProduct dP = (DiscountedProduct) product;
                    System.out.println(dP);
                } else if (product.getClass() == FixPriceProduct.class) {
                    FixPriceProduct fP = (FixPriceProduct) product;
                    System.out.println(fP);
                }
                if (product.isSpecial()) {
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
        return this.productMap.containsKey(productName);
    }

    public List<Product> deleteProduct(String productName) {
        List<Product> deletedProducts = new LinkedList<>();
        if (this.productMap.containsKey(productName)) {
            for (Product pr : this.productMap.get(productName)) {
                deletedProducts.add(pr);
            }
            this.productMap.remove(productName);
        }
        return deletedProducts;
    }

    public void clearBasket() {
        this.productMap.clear();
        countProduct = 0;
    }
}
