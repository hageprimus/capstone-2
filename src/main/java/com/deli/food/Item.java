package com.deli.food;

import java.math.BigDecimal;

public interface Item {
    BigDecimal getPrice();
    String toReceipt();
    default int getPriority() {
        return 0;
    }
}
