package com.indivaragroup.polimorphism.traditional.food.stall.menu;

import java.math.BigDecimal;

public abstract class MenuItem {
    protected String name;
    protected BigDecimal basePrice;

    public MenuItem(String name, BigDecimal basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public abstract BigDecimal getPrice();
    public abstract void displayInfo();
}