package com.deli.food;

import java.math.BigDecimal;

public abstract class Item {
    private String name;

    public Item() {
        this.name = "";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract BigDecimal getPrice();
    public abstract String toReceipt();
    public int getPriority() {
        return 0;
    }
}
