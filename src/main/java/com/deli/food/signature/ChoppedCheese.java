package com.deli.food.signature;

import com.deli.data.DeliData;
import com.deli.food.Sandwich;

public class ChoppedCheese extends Sandwich {
    public ChoppedCheese() {
        super(DeliData.SIGNATURE_LIST[2], "", "white", true);
        setMeat("steak", true);
        setCheese("american", true);
        setTopping("lettuce", true);
        setTopping("tomato", true);
        setTopping("jalapeno", true);
        setSauce("mayo", true);
        setSauce("ketchup", true);
    }
}
