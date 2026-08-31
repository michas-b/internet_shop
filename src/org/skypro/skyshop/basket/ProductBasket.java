package org.skypro.skyshop.basket;


import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;

import java.util.*;
import java.util.stream.Collectors;

public class ProductBasket {
    private String accountName;
    private final Map<String, LinkedList<Product>> productMap = new HashMap<>();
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
        return productMap.values().stream()
                .flatMap(Collection::stream)
                .mapToInt(Product::getProductPrice)
                .sum();
    }

    public void printBasket() {
        long countSpecialProduct = getSpecialCount();
        if (this.countProduct == 0) {
            System.out.println("В корзине пусто");
        } else {
            productMap.values().stream()
                    .flatMap(Collection::stream)
                    .forEach(product -> {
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
                    });
            System.out.println("Итого: " + this.getTotalPrice());
            System.out.println("Специальных товаров: " + countSpecialProduct);
        }
    }

    private long getSpecialCount() {
        return productMap.values().stream()
                .flatMap(Collection::stream)
                .filter(Product::isSpecial)
                .count();
    }

    public boolean searchProduct(String productName) {
        return this.productMap.containsKey(productName);
    }

    public List<Product> deleteProduct(String productName) {
        List<Product> deletedProducts = new LinkedList<>();
        if (this.productMap.containsKey(productName)) {
            deletedProducts = this.productMap.get(productName)
                    .stream()
                    .collect(Collectors.toCollection(LinkedList::new));
            this.productMap.remove(productName);
        }
        return deletedProducts;
    }

    public void clearBasket() {
        this.productMap.clear();
        countProduct = 0;
    }
}
