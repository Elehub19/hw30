package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.exception.BestResultNotFound;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

import java.util.List;
import java.util.Set;

public class App {

    public static void main(String[] args) {
        SimpleProduct apple = new SimpleProduct("Яблоко", 50);
        SimpleProduct secondApple = new SimpleProduct("Яблоко", 55);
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

        Article article3 = new Article(
                "Молоко",
                "Это статья с таким же именем, как у продукта."
        );

        ProductBasket basket = new ProductBasket();

        basket.addProduct(apple);
        basket.addProduct(secondApple);
        basket.addProduct(banana);
        basket.addProduct(milk);
        basket.addProduct(tea);

        System.out.println("Содержимое корзины:");
        basket.printBasket();

        System.out.println();
        System.out.println("Удаляем существующий продукт Яблоко:");

        List<Product> removedProducts = basket.removeProductsByName("Яблоко");

        for (Product product : removedProducts) {
            System.out.println(product);
        }

        System.out.println();
        System.out.println("Корзина после удаления:");
        basket.printBasket();

        System.out.println();
        System.out.println("Удаляем несуществующий продукт Сыр:");

        List<Product> emptyRemovedProducts = basket.removeProductsByName("Сыр");

        if (emptyRemovedProducts.isEmpty()) {
            System.out.println("Список пуст");
        }

        System.out.println();
        System.out.println("Корзина после попытки удаления:");
        basket.printBasket();

        SearchEngine engine = new SearchEngine();

        engine.add(apple);
        engine.add(secondApple);
        engine.add(banana);
        engine.add(milk);
        engine.add(tea);

        engine.add(article1);
        engine.add(article2);
        engine.add(article3);

        System.out.println();
        System.out.println("Обычный поиск:");

        Set<Searchable> milkResults = engine.search("Молоко");
        System.out.println(milkResults);

        Set<Searchable> appleResults = engine.search("Яб");
        System.out.println(appleResults);

        Set<Searchable> calciumResults = engine.search("кальций");
        System.out.println(calciumResults);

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
