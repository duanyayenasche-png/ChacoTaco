package com.pluralsight;

import java.util.ArrayList;
import java.util.List;
// Here is all the taco details and options at the restaurant and also corn or flour options
public class Taco  {
    private String size;
    private String shell;
    private String meat;
    private boolean extraCheese;
    private List<String> toppings = new ArrayList<>();
    private List<String> sauces = new ArrayList<>();

    public Taco(String size, String shell, String meat, boolean extraCheese, List<String> toppings, List<String> sauces) {
        this.size = size;
        this.shell = shell;
        this.meat = meat;
        this.extraCheese = extraCheese;
        this.toppings = toppings;
        this.sauces = sauces;
    }
    public void addTopping(String topping) {
        toppings.add(topping);
    }

    public void addSauce(String sauce) {
        sauces.add(sauce);
    }
    public double getPrice() {

        return 0;
    }


}

