package com.deli.food.signature;

import com.deli.data.DeliData;
import com.deli.food.Sandwich;

public class Cheesesteak extends Sandwich {
    public Cheesesteak() {
        super(DeliData.SIGNATURE_LIST[1], "", "white", true);
        setMeat("steak", true);
        setCheese("whiz", true);
        setTopping("onion", true);
        setTopping("pepper", true);
        setSauce("mayo", true);
    }
}
