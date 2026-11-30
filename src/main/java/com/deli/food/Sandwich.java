package com.deli.food;

import java.math.BigDecimal;
import java.util.InputMismatchException;

public class Sandwich implements Item {
    private String name;
    private String size;
    private String bread;
    private boolean[] meats;
    private boolean[] cheeses;
    private boolean[] toppings;
    private boolean[] sauces;
    private boolean extraMeat;
    private boolean extraCheese;

    private static final String[] MEAT_LIST = {"steak", "ham", "salami", "roast beef", "chicken", "bacon"};
    private static final String[] CHEESE_LIST = {"american, provolone, cheddar, swiss"};
    private static final String[] TOPPING_LIST = {"lettuce", "peppers", "onions", "tomatoes", "jalapenos", "cucumbers", "pickles", "guacamole", "mushrooms"};
    private static final String[] SAUCE_LIST = {"mayonnaise", "mustard", "ketchup", "italian", "thousand", "vinaigrette"};


    private enum SANDWICH_PRICE {
        SMALL(5.50),
        MEDIUM(7.00),
        LARGE(8.50);

        private final double price;

        SANDWICH_PRICE(double price) {
            this.price = price;
        }

        public double getPrice() {
            return price;
        }
    };

    //region Getters/Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getBread() {
        return bread;
    }

    public void setBread(String bread) {
        this.bread = bread;
    }

    public boolean[] getMeats() {
        return meats;
    }

    public void setMeats(boolean[] meats) {
        this.meats = meats;
    }

    public boolean[] getCheeses() {
        return cheeses;
    }

    public void setCheeses(boolean[] cheeses) {
        this.cheeses = cheeses;
    }

    public boolean[] getToppings() {
        return toppings;
    }

    public void setToppings(boolean[] toppings) {
        this.toppings = toppings;
    }

    public boolean[] getSauces() {
        return sauces;
    }

    public void setSauces(boolean[] sauces) {
        this.sauces = sauces;
    }

    public boolean isExtraMeat() {
        return extraMeat;
    }

    public void setExtraMeat(boolean extraMeat) {
        this.extraMeat = extraMeat;
    }

    public boolean isExtraCheese() {
        return extraCheese;
    }

    public void setExtraCheese(boolean extraCheese) {
        this.extraCheese = extraCheese;
    }
    //endregion

    @Override
    public BigDecimal getPrice() {
        switch (size.toLowerCase()) {
            case "small" -> {
                return BigDecimal.valueOf(Sandwich.SANDWICH_PRICE.SMALL.getPrice());
            }
            case "medium" -> {
                return BigDecimal.valueOf(Sandwich.SANDWICH_PRICE.MEDIUM.getPrice());
            }
            case "large" -> {
                return BigDecimal.valueOf(Sandwich.SANDWICH_PRICE.LARGE.getPrice());
            }
            default -> {
                throw new InputMismatchException();
            }
        }
    }

    @Override
    public String toString() {
//        return String.format("%s|%s|%s|%s|%s|%s|%s|%b|%b",
//                getClass().getSimpleName(), getName(), getSize(), getBreadType(),
//                getMeatType(), getCheeseType(), getSauceType(), isExtraMeat(), isExtraCheese());
    }

    @Override
    public String toReceipt() {
//        String format = """
//                %s
//                    Meat:
//                """
//        return
    }
}
