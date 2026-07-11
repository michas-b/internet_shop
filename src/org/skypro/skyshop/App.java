package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

public class App {
    public static void main(String[] args) {

        SimpleProduct battery = new SimpleProduct("батарейка", 100);
        SimpleProduct toy = new SimpleProduct("игрушка", 300);
        FixPriceProduct iceСream = new FixPriceProduct("мороженное");
        SimpleProduct phone = new SimpleProduct("телефон", 1000);
        SimpleProduct mouse = new SimpleProduct("мышь", 200);
        DiscountedProduct car = new DiscountedProduct("автомобиль", 2000000, 15);
        ProductBasket basketMisha = new ProductBasket("Misha");

        basketMisha.addProduct(battery); // Добавление продукта в корзину.
        basketMisha.addProduct(toy); // Добавление продукта в корзину.
        basketMisha.printBasket(); // Печать содержимого корзины с несколькими товарами.
        System.out.println("Итоговая стоимость корзины с несколькими товарами: " + basketMisha.getTotalPrice());// Получение стоимости корзины с несколькими товарами.
        basketMisha.addProduct(iceСream); // Добавление продукта в корзину.
        basketMisha.addProduct(phone); // Добавление продукта в корзину.
        basketMisha.addProduct(car); // Добавление продукта в корзину.
        basketMisha.addProduct(mouse); // Добавление продукта в заполненную корзину, в которой нет свободного места.
        basketMisha.printBasket(); // Печать содержимого корзины.
        System.out.println("Общая сумма корзины: " + basketMisha.getTotalPrice());
        System.out.println("Поиск в корзине мороженное: " + basketMisha.searchProduct("мороженное")); // Поиск товара, который есть в корзине.
        System.out.println("Поиск в корзине мышь: " + basketMisha.searchProduct("мышь")); // Поиск товара, которого нет в корзине.
        basketMisha.clearBasket(); // Очистка корзины.
        basketMisha.printBasket(); // Печать содержимого пустой корзины.
        System.out.println("Итоговая стоимость пустой корзины: " + basketMisha.getTotalPrice()); // Получение стоимости пустой корзины.
        System.out.println("Поиск в корзине мороженное: " + basketMisha.searchProduct("мороженное")); // Поиск товара по имени в пустой корзине.

        SearchEngine searchEngine = new SearchEngine(16);

        System.out.println("addSearchable(toy) = " + searchEngine.addSearchable(toy));
        System.out.println("addSearchable(toy) = " + searchEngine.addSearchable(toy));
        System.out.println("addSearchable(toy) = " + searchEngine.addSearchable(toy));
        System.out.println("addSearchable(iceСream) = " + searchEngine.addSearchable(iceСream));
        System.out.println("addSearchable(iceСream) = " + searchEngine.addSearchable(iceСream));
        System.out.println("addSearchable(iceСream) = " + searchEngine.addSearchable(iceСream));
        System.out.println("addSearchable(phone) = " + searchEngine.addSearchable(phone));
        Article batteryArticle = new Article("battery", "батарея");
        System.out.println("addSearchable(batteryArticle) = " + searchEngine.addSearchable(batteryArticle));
        System.out.println("addSearchable(batteryArticle) = " + searchEngine.addSearchable(batteryArticle));
        System.out.println("addSearchable(batteryArticle) = " + searchEngine.addSearchable(batteryArticle));
        System.out.println("addSearchable(batteryArticle) = " + searchEngine.addSearchable(batteryArticle));
        System.out.println("addSearchable(batteryArticle) = " + searchEngine.addSearchable(batteryArticle));
        System.out.println("addSearchable(batteryArticle) = " + searchEngine.addSearchable(batteryArticle));
        Article toyArticle = new Article("toy", "игрушка");
        System.out.println("addSearchable(toyArticle) = " + searchEngine.addSearchable(toyArticle));
        System.out.println("addSearchable(car) = " + searchEngine.addSearchable(car));
        System.out.println("addSearchable(car) = " + searchEngine.addSearchable(car));

        Searchable[] resultsSearch = searchEngine.search("car");

        for (int i = 0; i < resultsSearch.length; i++) {
            if (resultsSearch[i] != null) {
                System.out.println(resultsSearch[i].getStringRepresentation());
            }
        }

        Searchable[] resultsSearchNull = searchEngine.search(null);
        for (int i = 0; i < resultsSearchNull.length; i++) {
            if (resultsSearchNull[i] != null) {
                System.out.println(resultsSearchNull[i].getStringRepresentation());
            }
        }
        //  исключения
        try {
            FixPriceProduct exeptProd = new FixPriceProduct(null);
        } catch (Exception exeption) {
            System.out.println(exeption.getMessage());
        }
        try {
            SimpleProduct exeptProd1 = new SimpleProduct("null", -19);
        } catch (Exception exeption) {
            System.out.println(exeption.getMessage());
        }
        try {
            DiscountedProduct exeptProd2 = new DiscountedProduct("null", 19, 101);
        } catch (Exception exeption) {
            System.out.println(exeption.getMessage());
        }
        try {
            System.out.println(searchEngine.bestSearchable("toy").getStringRepresentation());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(searchEngine.bestSearchable("abc").getSearchTerm());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(searchEngine.bestSearchable("t").getSearchTerm());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
