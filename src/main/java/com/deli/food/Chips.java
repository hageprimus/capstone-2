package com.deli.food;

import java.math.BigDecimal;

public class Chips extends Side {
    //TODO: maybe put this somewhere else?
    private static final double CHIP_PRICE = 1.50;
    public Chips() {
        super("Chips", BigDecimal.valueOf(CHIP_PRICE));
    }
}
