package com.pluralsight;

public class Drink {

    public double price ;

    public String size;
    public String flavor;

// Here I am getting my constructor while also get and set is happening

    public Drink(double price, String size, String flavor) {
        this.price = price;
        this.size = size;
        this.flavor = flavor;
    }
// Here we are getting the price, size, and flavors for the drinks.
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }
}







