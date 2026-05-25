package com.indivaragroup.polimorphism.traditional.food.stall.menu.beverage;

import com.indivaragroup.polimorphism.traditional.food.stall.menu.Beverage;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class Coffee extends Beverage {
    public Coffee(String name, BigDecimal basePrice, BigDecimal iceModifier, BigDecimal sweetModifier, BigDecimal lessSugarModifier) {
        super(name, basePrice, iceModifier, sweetModifier, lessSugarModifier);
    }

    @Override
    public BigDecimal getPrice() {
        return basePrice;
    }

    @Override
    public void displayInfo() {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        BigDecimal coldPrice = basePrice.add(iceModifier);
        BigDecimal hotPrice = basePrice;

        System.out.println("  " + name);
        System.out.println("  Sub-Kategori");
        System.out.println("  - Dingin/Panas                  : " + currencyFormat.format(coldPrice) + " / " + currencyFormat.format(hotPrice));
        System.out.println("  - Manis/Kurang Gula/Tanpa Gula  : +" + currencyFormat.format(sweetModifier) + " / +" + currencyFormat.format(lessSugarModifier) + " / +" + currencyFormat.format(BigDecimal.ZERO));
        System.out.println();
    }
}