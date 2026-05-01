package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;

public class App {
    public static void main(String[] args) {

        Product battery = new Product("батаерйка", 100);
        Product toy = new Product("игрушка", 300);
        Product iceСream = new Product("мороженное", 170);
        Product phone = new Product("телефон", 1000);
        Product mouse = new Product("мышь", 200);
        Product car = new Product("автомобиль", 2000000);
        ProductBasket basketMisha = new ProductBasket("Misha");

        basketMisha.addProduct(battery); // Добавление продукта в корзину.
        basketMisha.addProduct(toy); // Добавление продукта в корзину.
        basketMisha.printBasket(); // Печать содержимого корзины с несколькими товарами.
        System.out.println("Итоговая стоимость корзины с несколькими товарами: " + basketMisha.getTotalPrice());// Получение стоимости корзины с несколькими товарами.
        basketMisha.addProduct(iceСream); // Добавление продукта в корзину.
        basketMisha.addProduct(phone); // Добавление продукта в корзину.
        basketMisha.addProduct(mouse); // Добавление продукта в корзину.
        basketMisha.addProduct(car); // Добавление продукта в заполненную корзину, в которой нет свободного места.
        System.out.println("Общая сумма корзины: " + basketMisha.getTotalPrice());
        System.out.println("поиск в корзине мороженное: " + basketMisha.searchProduct("мороженное")); // Поиск товара, который есть в корзине.
        System.out.println("поиск в корзине автомобиль: " + basketMisha.searchProduct("автомобиль")); // Поиск товара, которого нет в корзине.
        basketMisha.clearBasket(); // Очистка корзины.
        basketMisha.printBasket(); // Печать содержимого пустой корзины.
        System.out.println("Итоговая стоимость пустой корзины: " + basketMisha.getTotalPrice()); // Получение стоимости пустой корзины.
        System.out.println("поиск в корзине мороженное: " + basketMisha.searchProduct("мороженное")); // Поиск товара по имени в пустой корзине.
    }
}
