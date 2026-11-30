package com.deli.food;

import java.math.BigDecimal;
import java.util.InputMismatchException;

public class Drink implements Item {
    private enum DRINK_PRICE {
        SMALL(2.00),
        MEDIUM(2.50),
        LARGE(3.00);

        private final double price;

        DRINK_PRICE(double price) {
            this.price = price; 
        }

        public double getPrice() {
            return price;
        }
    };

    private String name;
    private String size;

    public Drink(String name, String size) {
        this.name = name;
        this.size = size;
    }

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
    //endregion

    @Override
    public BigDecimal getPrice() {
        switch (size.toLowerCase()) {
            case "small" -> {
                return BigDecimal.valueOf(DRINK_PRICE.SMALL.getPrice());
            }
            case "medium" -> {
                return BigDecimal.valueOf(DRINK_PRICE.MEDIUM.getPrice());
            }
            case "large" -> {
                return BigDecimal.valueOf(DRINK_PRICE.LARGE.getPrice());
            }
            default -> {
                throw new InputMismatchException();
            }
        }
    }

    @Override
    public String toString() {
        return String.format("%s|%s|%s|%.2f", getClass().getSimpleName(), getName(), getSize(), getPrice());
    }

    @Override
    public String toReceipt() {
        return String.format("%S %s: $%.2f", getSize(), getName(), getPrice());
    }
}
