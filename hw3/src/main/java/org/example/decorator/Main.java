package org.example.decorator;

import org.example.decorator.decorators.*;
import org.example.decorator.drink.CoffeeDrink;
import org.example.decorator.drink.Drink;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        final Drink americano =
                new EspressoDecorator(
                        new HotWaterDecorator(
                                new CoffeeDrink()
                        )
                );

        System.out.println("Americano:\n" + americano);

        final Drink cinnamonLatte =
                new MilkDecorator(
                        new MilkDecorator(
                                new EspressoDecorator(
                                        new CinnamonDecorator(
                                                new CoffeeDrink()
                                        )
                                )
                        )
                );

        System.out.println("Cinnamon latte:\n" + cinnamonLatte);
    }
}
