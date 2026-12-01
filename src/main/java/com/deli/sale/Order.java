package com.deli.sale;
import com.deli.food.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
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

    //TODO: find a better way to do this that isn't so brittle
    public int getItemCount(String itemType) {
        switch (itemType.toLowerCase()) {
            case "sandwich" -> {return (int) items.stream().filter(i -> i instanceof Sandwich).count();}
            case "side"     -> {return (int) items.stream().filter(i -> i instanceof Side).count();}
            case "drink"    -> {return (int) items.stream().filter(i -> i instanceof Drink).count();}
            default         -> {return 0;}
        }
    }

    public void addItem(Item i) {
        items.add(i);
    }

    //TODO: format order output for menu
    public void display() {
        for (Item i : items) System.out.println(i.toReceipt());
    }

    //TODO: format order output for receipt
    public String toReceipt() {
        StringBuilder output = new StringBuilder();
        items.sort(Comparator.comparing(Item::getPriority));    //Sort all items by internal priority
        for (Item i : items) {
            output.append(toReceipt()).append("\n");
        }
        return output.toString();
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
