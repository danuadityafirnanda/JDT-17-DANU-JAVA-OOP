package com.indivaragroup.polimorphism.traditional.food.stall.menu.food;

import com.indivaragroup.polimorphism.traditional.food.stall.menu.Food;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class Meat extends Food {
    private BigDecimal friedModifier;
    private BigDecimal boiledModifier;

    public Meat(String name, BigDecimal basePrice, BigDecimal friedModifier, BigDecimal boiledModifier) {
        super(name, basePrice, "Daging");
        this.friedModifier = friedModifier;
        this.boiledModifier = boiledModifier;
    }

    @Override
    public BigDecimal getPrice() {
        return basePrice;
    }

    @Override
    public void displayInfo() {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        BigDecimal friedPrice = basePrice.add(friedModifier);
        BigDecimal boiledPrice = basePrice.add(boiledModifier);

        System.out.println("  " + name);
        System.out.println("  Sub-Kategori");
        System.out.println("  - Goreng/Rebus                  : " + currencyFormat.format(friedPrice) + " / " + currencyFormat.format(boiledPrice));
        System.out.println();
    }
}