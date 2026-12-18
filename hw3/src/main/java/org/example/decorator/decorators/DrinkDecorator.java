package org.example.decorator.decorators;

import org.example.decorator.drink.Drink;

public abstract class DrinkDecorator implements Drink {
    protected final Drink drink;

    public DrinkDecorator(Drink drink) {
        this.drink = drink;
    }

    @Override
    public String toString() {
        return "Price: " + this.getPrice() + "\n" + this.getDescription() + "\n";
    }
}
