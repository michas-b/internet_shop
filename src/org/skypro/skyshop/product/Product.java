package org.skypro.skyshop.product;

import org.skypro.skyshop.search.Searchable;

import java.util.Objects;

public abstract class Product implements Searchable {
    private final String productName;

    public Product(String productName) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть пустым");
        } else {
            this.productName = productName;
        }
    }

    public String getProductName() {
        if (this.productName == null || this.productName.isBlank()) {
            return null;
        } else {
            return productName;
        }
    }

    public abstract int getProductPrice();

    public abstract boolean isSpecial();

    @Override
    public String getNameSearchable() {
        return this.getProductName();
    }

    @Override
    public String getSearchTerm() {
        return this.getProductName();
    }

    @Override
    public String getTypeSearchable() {
        return "PRODUCT";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(productName, product.productName);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(productName);
    }
}
