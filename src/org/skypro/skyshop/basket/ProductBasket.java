package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class ProductBasket {

    private final Map<String, List<Product>> products = new HashMap<>();

    public void addProduct(Product product) {
        products.computeIfAbsent(product.getName(), key -> new LinkedList<>()).add(product);
    }

    public int getTotalCost() {

        int total = 0;

        for (List<Product> productList : products.values()) {
            for (Product product : productList) {
                total += product.getPrice();
            }
        }

        return total;
    }

    public void printBasket() {

        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }

        int specialCount = 0;

        for (List<Product> productList : products.values()) {
            for (Product product : productList) {

                System.out.println(product);

                if (product.isSpecial()) {
                    specialCount++;
                }
            }
        }

        System.out.println("Итого: " + getTotalCost());
        System.out.println("Специальных товаров: " + specialCount);
    }

    public void printContents() {
        printBasket();
    }

    public boolean containsProduct(String name) {
        return products.containsKey(name);
    }

    public List<Product> removeProductsByName(String name) {

        List<Product> removedProducts = products.remove(name);

        if (removedProducts == null) {
            return new LinkedList<>();
        }

        return removedProducts;
    }

    public void clear() {
        products.clear();
    }
}
