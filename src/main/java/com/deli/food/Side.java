package com.deli.food;

import java.math.BigDecimal;

public class Side implements Item {
    private String name;
    private BigDecimal price;

    private static final int PRIORITY = 1;

    public Side() {
        this.name = "";
        this.price = BigDecimal.ZERO;
    }

    public Side(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }

    //region Getters/Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    //endregion

    @Override
    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("%s|%s|%.2f", getClass().getSimpleName(), getName(), getPrice());
    }

    @Override
    public int getPriority() {
        return PRIORITY;
    }

    @Override
    public String toReceipt() {
        return String.format("%s: $%.2f", getName(), getPrice());
    }
}
