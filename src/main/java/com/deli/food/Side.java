package com.deli.food;

import com.deli.data.ItemFormatter;

import java.math.BigDecimal;

public class Side extends Item {
    private BigDecimal price;
    private static final int PRIORITY = 1;

    public Side() {
        super();
        this.price = BigDecimal.ZERO;
    }

    @Override
    //Sides do not have a size, so override this method to prevent setting this field
    public void setSize(String size) {}

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Override
    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public int getPriority() {
        return PRIORITY;
    }

    @Override
    public String toReceipt() {
        return String.format("%s: $%.2f", ItemFormatter.format(getName()), getPrice());
    }
}
