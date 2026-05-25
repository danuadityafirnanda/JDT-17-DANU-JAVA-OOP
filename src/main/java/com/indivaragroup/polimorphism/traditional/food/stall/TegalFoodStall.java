package com.indivaragroup.polimorphism.traditional.food.stall;

import com.indivaragroup.interfacing.traditional.food.stall.TegalFoodStallAction;
import com.indivaragroup.polimorphism.traditional.food.stall.menu.MenuItem;
import com.indivaragroup.polimorphism.traditional.food.stall.menu.beverage.Tea;
import com.indivaragroup.polimorphism.traditional.food.stall.menu.beverage.Coffee;
import com.indivaragroup.polimorphism.traditional.food.stall.menu.beverage.Juice;
import com.indivaragroup.polimorphism.traditional.food.stall.menu.food.Fritter;
import com.indivaragroup.polimorphism.traditional.food.stall.menu.food.Meat;

import java.util.ArrayList;
import java.util.List;

public class TegalFoodStall implements TegalFoodStallAction {
    private List<MenuItem> menuItems;

    public TegalFoodStall() {
        menuItems = new ArrayList<>();
    }

    public void addMenuItem(MenuItem item) {
        menuItems.add(item);
    }

    public void showMenu() {
        System.out.println("==========================WARUNG MAKAN TEGAL ===============================\n");

        System.out.println("\n[ MENU MAKANAN ]");
        System.out.println("----------------------------------------------------------------------------");

        System.out.println(">> Kategori: Daging (Olahan Sapi, Ayam, Ikan)");
        for (MenuItem item : menuItems) {
            if (item instanceof Meat) {
                item.displayInfo();
            }
        }

        System.out.println(">> Kategori: Gorengan");
        for (MenuItem item : menuItems) {
            if (item instanceof Fritter) {
                item.displayInfo();
            }
        }

        System.out.println("[ MENU MINUMAN ]");
        System.out.println("----------------------------------------------------------------------------");

        System.out.println(">> Kategori: Teh");
        for (MenuItem item : menuItems) {
            if (item instanceof Tea) {
                item.displayInfo();
            }
        }

        System.out.println(">> Kategori: Kopi");
        for (MenuItem item : menuItems) {
            if (item instanceof Coffee) {
                item.displayInfo();
            }
        }

        System.out.println(">> Kategori: Jus");
        for (MenuItem item : menuItems) {
            if (item instanceof Juice) {
                item.displayInfo();
            }
        }

        System.out.println("================================================================\n");
    }
}