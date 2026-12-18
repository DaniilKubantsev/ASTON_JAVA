package org.example.decorator.decorators;

import org.example.decorator.drink.Drink;

public class HotWaterDecorator extends DrinkDecorator {
    public HotWaterDecorator(Drink drink) {
        super(drink);
    }

    @Override
    public String getDescription() {
        return drink.getDescription() + "hot water\n";
    }

    @Override
    public double getPrice() {
        return drink.getPrice() + 10.0;
    }
}
