package com.indivaragroup.polimorphism.traditional.food.stall.menu;

import java.math.BigDecimal;

public abstract class Beverage extends MenuItem {
    protected BigDecimal iceModifier;
    protected BigDecimal sweetModifier;
    protected BigDecimal lessSugarModifier;

    public Beverage(String name, BigDecimal basePrice, BigDecimal iceModifier, BigDecimal sweetModifier, BigDecimal lessSugarModifier) {
        super(name, basePrice);
        this.iceModifier = iceModifier;
        this.sweetModifier = sweetModifier;
        this.lessSugarModifier = lessSugarModifier;
    }
}