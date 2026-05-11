package org.skypro.skyshop.product;

public class FixPriceProduct extends Product{
    public static final double FIX_PRICE = 10.0;
    double price = 0;

    public FixPriceProduct(String name) {
        super(name);
        this.price = FIX_PRICE;
    }

@Override
    public double getPrice() {
        return FIX_PRICE;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public String toString() {
        return getName() + ": Фиксированная цена " + FIX_PRICE;
    }
}