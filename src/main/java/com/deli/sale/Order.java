package com.deli.sale;
import com.deli.food.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Item> items;
    private LocalDateTime time;

    public Order() {
        items = new ArrayList<>();
        time = LocalDateTime.now();
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void addItem(Item i) {
        items.add(i);
    }

    //TODO: format order output for menu
    public void display() {

    }

    //TODO: format order output for receipt
    public String toReceipt() {
        return "";
    }

    @Override
    //TODO: format order output to csv
    public String toString() {
        return "Order{" +
                "items=" + items +
                ", time=" + time +
                '}';
    }

}
