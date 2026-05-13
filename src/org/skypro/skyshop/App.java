package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.SearchEngine;

import java.util.Arrays;

public class App {

    public static void main(String[] args) {

        SimpleProduct apple = new SimpleProduct("Яблоко", 50);
        SimpleProduct banana = new SimpleProduct("Банан", 70);

        DiscountedProduct milk =
                new DiscountedProduct("Молоко", 120, 20);

        FixPriceProduct tea =
                new FixPriceProduct("Чай");

        Article article1 = new Article(
                "Как выбрать яблоки",
                "Яблоки должны быть свежими."
        );

        Article article2 = new Article(
                "Польза молока",
                "Молоко содержит кальций."
        );

        SearchEngine engine = new SearchEngine(20);

        engine.add(apple);
        engine.add(banana);
        engine.add(milk);
        engine.add(tea);

        engine.add(article1);
        engine.add(article2);

        System.out.println(Arrays.toString(engine.search("Молоко")));
        System.out.println(Arrays.toString(engine.search("Яб")));
        System.out.println(Arrays.toString(engine.search("кальций")));
    }
}