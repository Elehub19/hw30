package org.skypro.skyshop.org.skypro.skyshop.exception;

public class BestResultNotFound extends Exception {

    public BestResultNotFound(String search) {
        super("Для поискового запроса " + search + " ничего не найдено");
    }
}
