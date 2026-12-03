package com.pluralsight;

import java.util.ArrayList;
import java.util.List;
// here I am creating the list for each item category so it reads multiple methods
public class Order {
    private final List<Taco> tacos = new ArrayList<>();
    private final List<Drink> drinks = new ArrayList<>();
    private final List<ChipsSalsa> chipsAndSalsas = new ArrayList<>();

    public void addTaco(Taco taco) {
        tacos.add(taco);
    }

    public void addDrink(Drink drink) {
        drinks.add(drink);
    }

    public void addChipsSalsa(ChipsSalsa chips) {

        chipsAndSalsas.add(chips);
    }

    public double getTotalPrice() {
        double total = 0;

        for (Taco taco : tacos) {
            total += taco.getPrice();
        }
        for (Drink drink : drinks) {
            total += drink.getPrice();
        }
        for (ChipsSalsa chips : chipsAndSalsas) {
            total += chips.getPrice();
        }

        return total;
    }









}
