package com.deli.food;

import java.math.BigDecimal;

public abstract class Side implements Item {
    private String name;
    private BigDecimal price;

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
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return String.format("%s|%s|%.2f", this.getClass().getSimpleName(), name, price);
    }

    @Override
    public String toReceipt() {
        return String.format("%s: $%.2f", name, price);
    }
}
