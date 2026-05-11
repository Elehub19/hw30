package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    private final double price;
    //private  final double basePrice;
    private final int discountPercent;//cкидка в процентах

    public DiscountedProduct(String name, double price, int discountPercent) {
        super(name);
        this.price = price;
        this.discountPercent = discountPercent;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public double getPrice() {
        return getPrice() * (100 - discountPercent) / 100;
    }


    @Override
    public String toString() {
        return getName() + ": " + getPrice() + " (скидка " + discountPercent + "%)";
    }
}