package com.deli.food.signature;

import com.deli.data.DeliData;
import com.deli.food.Sandwich;

public class FrenchDip extends Sandwich {
    public FrenchDip() {
        super(DeliData.SIGNATURE_LIST[3], "", "sourdough", true);
        setMeat("beef", true);
        setCheese("swiss", true);
        setTopping("onion", true);
        setSauce("mayo", true);
    }
}
