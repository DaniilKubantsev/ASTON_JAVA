package org.example.builder;


public class Main {

    public static void main(String[] args) {
        Pizza pizza = new Pizza.Builder()
                .addCheese()
                .addHam()
                .addSauce()
                .build();

        System.out.println(pizza);
    }
}
