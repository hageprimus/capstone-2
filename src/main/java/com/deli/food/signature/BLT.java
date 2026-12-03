package com.deli.food.signature;

import com.deli.data.*;
import com.deli.food.Sandwich;

public class BLT extends Sandwich {
    public BLT() {
        super(DeliData.SIGNATURE_LIST[0], "", "white", true);
        setMeat("bacon", true);
        setTopping("lettuce", true);
        setTopping("tomato", true);
        setSauce("mayo", true);
    }
}
