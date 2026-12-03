package com.deli.food;

import com.deli.data.DeliData;
import com.deli.data.ItemFormatter;

import java.math.BigDecimal;

public class Drink extends Item {
    public Drink() {super(2);}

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
    public String toReceipt() {
        return String.format("%s %s: $%.2f", ItemFormatter.format(getSize()), ItemFormatter.format(getName()), getPrice());
    }
}
