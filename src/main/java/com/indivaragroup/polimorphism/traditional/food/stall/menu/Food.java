package com.indivaragroup.polimorphism.traditional.food.stall.menu;

import com.indivaragroup.polimorphism.traditional.food.stall.menu.MenuItem;
import java.math.BigDecimal;

public abstract class Food extends MenuItem {
    protected String category;

    public Food(String name, BigDecimal basePrice, String category) {
        super(name, basePrice);
        this.category = category;
    }
}