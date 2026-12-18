package org.example.decorator.decorators;

import org.example.decorator.drink.Drink;

public class EspressoDecorator extends DrinkDecorator {
    public EspressoDecorator(Drink drink) {
        super(drink);
    }

    @Override
    public String getDescription() {
        return drink.getDescription() + "espresso shot\n";
    }

    @Override
    public double getPrice() {
        return drink.getPrice() + 100.0;
    }
}
