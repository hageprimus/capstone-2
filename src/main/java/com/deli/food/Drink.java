package com.deli.food;

import java.math.BigDecimal;

public class Drink implements Item {
    private enum Price {
        SMALL(2.00),
        MEDIUM(2.50),
        LARGE(3.00);

        private final double price;

        Price(double price) {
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
        try {
            Price value = Price.valueOf(getSize().toUpperCase());
            return BigDecimal.valueOf(value.getPrice());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid size data for drink!");
            e.printStackTrace();
        }
        return BigDecimal.ZERO;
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
