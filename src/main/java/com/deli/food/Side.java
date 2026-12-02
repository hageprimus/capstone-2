package com.deli.food;

import java.math.BigDecimal;

public class Side extends Item {
    private BigDecimal price;
    private static final int PRIORITY = 1;

    public Side() {
        super();
        this.price = BigDecimal.ZERO;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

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
