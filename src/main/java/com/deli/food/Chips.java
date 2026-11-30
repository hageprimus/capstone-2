package com.deli.food;

import java.math.BigDecimal;

public class Chips extends Side {
    private static final double CHIP_PRICE = 1.50;
    public Chips(String name) {
        super(name, BigDecimal.valueOf(CHIP_PRICE));
    }
}
