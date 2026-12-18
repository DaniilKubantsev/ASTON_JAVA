package org.example.decorator.decorators;

import org.example.decorator.drink.Drink;

public class SugarDecorator extends DrinkDecorator {
    public SugarDecorator(Drink drink) {
        super(drink);
    }

    @Override
    public String getDescription() {
        return drink.getDescription() + "sugar\n";
    }

    @Override
    public double getPrice() {
        return drink.getPrice() + 5.0;
    }
}
