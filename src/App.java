package org.skypro.skyshop;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;


public class App {
    public static void main(String[] args)
    {
        Product apple = new Product("Яблоко", 50);
        Product banana = new Product("Банан", 70);
        Product orange = new Product("Апельсин", 90);
        Product milk = new Product("Молоко", 120);
        Product bread = new Product("Хлеб", 40);
        Product cheese = new Product("Сыр", 200);
        Product cheese1 = new Product("Сыр", 200);

        ProductBasket basket = new ProductBasket();

        System.out.println("\nДобавляем продукты в корзину:");
        basket.addProduct(apple);
        basket.addProduct(banana);
        basket.addProduct(orange);
        basket.addProduct(milk);
        basket.addProduct(bread);

        System.out.println("\nПытаемся добавить продукт в заполненную корзину:");
        basket.addProduct(cheese);

        System.out.println("\nСодержимое корзины:");
        basket.printContents();

        System.out.println("\nОбщая стоимость корзины:");
        basket.getTotalCost();

        String searchName1 = "Яблоко";
        System.out.println("Есть ли " + searchName1 + " в корзине? " +
                basket.containsProduct(searchName1));

        String searchName2 = "Сыр";
        System.out.println("Есть ли " + searchName2 + " в корзине? " +
                basket.containsProduct(searchName2));

        System.out.println("\nОчищаем корзину ");
        basket.clear();

        System.out.println("Содержимое корзины после очистки: ");
        basket.printContents();

        System.out.println("Общая стоимость пустой корзины: " +
                basket.getTotalCost());

        System.out.println("Есть ли яблоко в пустой корзине? " +
                basket.containsProduct("Яблоко"));
    }
}

