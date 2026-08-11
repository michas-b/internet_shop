package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

import java.util.LinkedList;
import java.util.List;

public class App {
    public static void main(String[] args) throws BestResultNotFound {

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

        //-- LinkedList
        System.out.println("----- LinkedList -------");
        basketMisha.addProduct(battery); // Добавление продукта в корзину.
        basketMisha.addProduct(toy); // Добавление продукта в корзину.
        basketMisha.addProduct(iceСream); // Добавление продукта в корзину.
        basketMisha.addProduct(phone); // Добавление продукта в корзину.
        basketMisha.addProduct(car); // Добавление продукта в корзину.
        basketMisha.addProduct(mouse); // Добавление продукта в корзину.
        basketMisha.addProduct(battery); // Добавление продукта в корзину.
        basketMisha.addProduct(battery); // Добавление продукта в корзину.

        List<Product> prodList;
        prodList = basketMisha.deleteProduct("батарейка");
        if (prodList.isEmpty()) {
            System.out.println("Список удалённых товаров пуст.");
        }
        else {
            System.out.println("Список удалённых товаров: ");
            for (Product delProd : prodList) {
                System.out.println(delProd.toString());
            }
        }
        System.out.println("");
        basketMisha.printBasket();
        System.out.println("");

        prodList = basketMisha.deleteProduct("батарейка");
        if (prodList.isEmpty()) {
            System.out.println("Список удалённых товаров пуст.");
        }
        else {
            System.out.println("Список удалённых товаров: ");
            for (Product delProd : prodList) {
                System.out.println(delProd.toString());
            }
        }
        System.out.println("");

        //--- new searchEngine ---
        SearchEngine searchEngine = new SearchEngine();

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
        System.out.println();
        System.out.println(searchEngine.search("мороженное"));
        System.out.println();
        System.out.println(searchEngine.bestSearchable("toy"));


    }
}
