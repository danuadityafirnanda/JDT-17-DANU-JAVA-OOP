package com.indivaragroup.polimorphism.traditional.food.stall.menu.food;

import com.indivaragroup.polimorphism.traditional.food.stall.menu.Food;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class Fritter extends Food {
    public Fritter(String name, BigDecimal basePrice) {
        super(name, basePrice, "Gorengan");
    }

    @Override
    public BigDecimal getPrice() {
        return basePrice;
    }

    @Override
    public void displayInfo() {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        System.out.println("  " + name);
        System.out.println("  Harga Satuan                    : " + currencyFormat.format(basePrice));
        System.out.println();
    }
}