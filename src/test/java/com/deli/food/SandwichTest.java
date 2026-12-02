package com.deli.food;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SandwichTest {

    @org.junit.jupiter.api.Test
    void getPrice() {
        Sandwich test = new Sandwich();
        test.setName("test");
        test.setSize("medium");
        test.setBread("rye");
        test.setMeat("bacon", true);
        test.setMeat("chicken", true);
        test.setExtra("meat", true);
        test.setCheese("american", true);
        test.setExtra("cheese", true);
        test.setTopping("lettuce", true);
        test.setTopping("tomato", true);
        test.setSauce("mayo", true);
        assertEquals(BigDecimal.valueOf(14.10), test.getPrice());
    }
}