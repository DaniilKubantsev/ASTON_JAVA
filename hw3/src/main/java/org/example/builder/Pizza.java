package org.example.builder;

import java.util.Objects;

public final class Pizza {
    private final boolean cheese;
    private final boolean sauce;
    private final boolean ham;
    private final boolean mushrooms;

    public boolean isCheese() {
        return cheese;
    }

    public boolean isSauce() {
        return sauce;
    }

    public boolean isHam() {
        return ham;
    }

    public boolean isMushrooms() {
        return mushrooms;
    }

    @Override
    public int hashCode() {
        return Objects.hash(cheese, sauce, ham, mushrooms);
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "cheese=" + cheese +
                ", sauce=" + sauce +
                ", ham=" + ham +
                ", mushrooms=" + mushrooms +
                '}';
    }

    private Pizza(Builder builder) {
        this.cheese = builder.cheese;
        this.sauce = builder.sauce;
        this.mushrooms = builder.mushrooms;
        this.ham = builder.ham;
    }

    public static class Builder {
        private boolean cheese;
        private boolean sauce;
        private boolean ham;
        private boolean mushrooms;

        public Builder addCheese() {
            this.cheese = true;
            return this;
        }

        public Builder addSauce() {
            this.sauce = true;
            return this;
        }

        public Builder addMushrooms() {
            this.mushrooms = true;
            return this;
        }

        public Builder addHam() {
            this.ham = true;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}
