package com.deli.food;

import com.deli.data.DeliData;

import java.math.BigDecimal;

public class Drink extends Item {
    private String size;
    private static final int PRIORITY = 2;

    public Drink() {
        super();
        this.size = "";
    }

    //region Getters/Setters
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
            DeliData.DrinkPrices value = DeliData.DrinkPrices.valueOf(getSize().toUpperCase());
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
    public int getPriority() {
        return PRIORITY;
    }

    @Override
    public String toReceipt() {
        return String.format("%S %s: $%.2f", getSize(), getName(), getPrice());
    }
}
