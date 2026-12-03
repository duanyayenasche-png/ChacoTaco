package com.pluralsight;

import java.util.Scanner;

public class Userinterface {
    private final Scanner scanner = new Scanner(System.in);
    private Order order;
// here I am scanning and running my taco orders and details on the taco along with drinks.
    public void display() {
        while (true) {
            System.out.println("\n=== Chaco Taco ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> orderScreen();
                case "0" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }


    }

    private void orderScreen() {
        order = new Order();

        while (true) {
            System.out.println("\n--- Order ---");
            System.out.println("1) Add Taco");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips & Salsa");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

//       We are running and also making screens for each item on the taco and also chips & drink
            switch (choice) {
                case "1" -> tacoScreen();
                case "2" -> drinkScreen();
                case "3" -> chipsSalsaScreen();
                case "4" -> {
                    System.out.println("TODO: checkout and show total");
                    return;
                }
                case "0" -> {
                    System.out.println("Order cancelled.");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }



    }

    private void chipsSalsaScreen() {

        System.out.println("What size chips and salsa would you like? S, M , L?");
        String salsa = scanner.nextLine();

        System.out.println("Would you like salsa or Queso with your chips?");
    }

    public void tacoScreen(){
        System.out.println("Would you like a S taco,3 tacos,or Burrito");

        String size = scanner.nextLine();

        System.out.println("Would you like corn, or flour tort");

        String shell = scanner.nextLine();

        System.out.println("What type of protein? bbcoa, fajita, chicken, or pork?");
        String protein = scanner.nextLine();

        System.out.println("Would you like cheese? Mexican, cheddar, or provolone?");
        String cheese = scanner.nextLine();

        System.out.println("Would you like any other toppings? lettuce, tomato,?");
        String toppings = scanner.nextLine();

        System.out.println("Would you like your T/B dipped in Queso or Salsa");
        String Queso = scanner.nextLine();

        // As you can see we have options for food and drink options

    }

    public void drinkScreen(){
        System.out.println("What size drink would you like? S,M,L");

        String size = scanner.nextLine();

        System.out.println("What flavor drink would you like? Pepsi or sprite?");

        String flavor = scanner.nextLine();
    }



    }




