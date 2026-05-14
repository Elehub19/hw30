package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;

import java.util.Arrays;

public class App {

    public static void main(String[] args) {
        SimpleProduct apple = new SimpleProduct("Яблоко", 50);
        SimpleProduct banana = new SimpleProduct("Банан", 70);
        DiscountedProduct milk = new DiscountedProduct("Молоко", 120, 20);
        FixPriceProduct tea = new FixPriceProduct("Чай");

        Article article1 = new Article(
                "Как выбрать яблоки",
                "Яблоки должны быть свежими."
        );

        Article article2 = new Article(
                "Польза молока",
                "Молоко содержит кальций. Молоко полезно для костей."
        );

        SearchEngine engine = new SearchEngine(20);
        engine.add(apple);
        engine.add(banana);
        engine.add(milk);
        engine.add(tea);
        engine.add(article1);
        engine.add(article2);

        System.out.println("Обычный поиск:");
        System.out.println(Arrays.toString(engine.search("Молоко")));
        System.out.println(Arrays.toString(engine.search("Яб")));
        System.out.println(Arrays.toString(engine.search("кальций")));

        System.out.println();
        System.out.println("Проверка невалидных продуктов:");

        try {
            SimpleProduct wrongName = new SimpleProduct("", 100);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            SimpleProduct wrongPrice = new SimpleProduct("Груша", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            DiscountedProduct wrongBasePrice = new DiscountedProduct("Сок", -100, 10);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            DiscountedProduct wrongDiscount = new DiscountedProduct("Сыр", 200, 150);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            FixPriceProduct wrongFixPriceProduct = new FixPriceProduct("   ");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        System.out.println("Поиск лучшего результата:");

        try {
            System.out.println(engine.findBestResult("Молоко"));
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println(engine.findBestResult("Неизвестный товар"));
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }
    }
}