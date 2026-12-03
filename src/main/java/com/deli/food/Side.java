package com.deli.food;

import com.deli.data.ItemFormatter;

import java.math.BigDecimal;

public class Side extends Item {
    private BigDecimal price;

    public Side() {
        super(1);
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
    public String toReceipt() {
        return String.format("%s: $%.2f", ItemFormatter.format(getName()), getPrice());
    }
}
