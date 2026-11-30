package com.deli.food;

import java.math.BigDecimal;

public interface Item {
    BigDecimal getPrice();
    String toReceipt();
}
