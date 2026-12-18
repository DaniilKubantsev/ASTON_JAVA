package org.example.decorator.decorators;

import org.example.decorator.drink.Drink;

public class CinnamonDecorator extends DrinkDecorator {
    public CinnamonDecorator(Drink drink) {
        super(drink);
    }

    @Override
    public String getDescription() {
        return drink.getDescription() + "cinnamon\n";
    }

    @Override
    public double getPrice() {
        return drink.getPrice() + 5.0;
    }
}
