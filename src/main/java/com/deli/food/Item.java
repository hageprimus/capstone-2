package com.deli.food;

import java.math.BigDecimal;

public abstract class Item {
    private String name;
    private String size;

    public Item() {
        this.name = "";
        this.size = "";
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

    public abstract BigDecimal getPrice();
    public abstract String toReceipt();
    public int getPriority() {
        return 0;
    }
}
