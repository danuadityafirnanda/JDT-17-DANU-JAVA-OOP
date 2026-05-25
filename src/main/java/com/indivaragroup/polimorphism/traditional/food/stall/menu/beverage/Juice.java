package com.indivaragroup.polimorphism.traditional.food.stall.menu.beverage;

import com.indivaragroup.polimorphism.traditional.food.stall.menu.Beverage;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class Juice extends Beverage {
    public Juice(String name, BigDecimal basePrice, BigDecimal sweetModifier, BigDecimal lessSugarModifier) {
        super(name, basePrice, BigDecimal.ZERO, sweetModifier, lessSugarModifier);
    }

    @Override
    public BigDecimal getPrice() {
        return basePrice;
    }

    @Override
    public void displayInfo() {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

        System.out.println("  " + name + "   : " + currencyFormat.format(basePrice));
        System.out.println("  Sub-Kategori");
        System.out.println("  - Manis/Kurang Gula/Tanpa Gula  : +" + currencyFormat.format(sweetModifier) + " / +" + currencyFormat.format(lessSugarModifier) + " / +" + currencyFormat.format(BigDecimal.ZERO));
        System.out.println();
    }
}