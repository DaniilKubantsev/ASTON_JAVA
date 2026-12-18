package org.example.decorator.decorators;

import org.example.decorator.drink.Drink;

public class MilkDecorator extends DrinkDecorator {
    public MilkDecorator(Drink drink) {
        super(drink);
    }

    @Override
    public String getDescription() {
        return drink.getDescription() + "milk\n";
    }

    @Override
    public double getPrice() {
        return drink.getPrice() + 15.0;
    }
}
