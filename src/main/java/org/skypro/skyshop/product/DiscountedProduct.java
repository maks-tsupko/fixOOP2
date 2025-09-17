package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    private final int price;
    private final int discount;

    public DiscountedProduct(String name, int price, int discount) {
        super(name);
        if (price < 0 || discount < 0) throw new IllegalArgumentException("Цена и скидка не могут быть отрицательными");
        this.price = price;
        this.discount = discount;
    }

    @Override
    public int getPrice() {
        return price - discount;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }
}
