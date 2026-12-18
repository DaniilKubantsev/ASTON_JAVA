package org.example.decorator.drink;

public class CoffeeDrink implements Drink{
    @Override
    public String getDescription() {
        return "Coffee drink with:\n";
    }

    @Override
    public double getPrice() {
        return 0.0;
    }


}
