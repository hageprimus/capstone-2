package com.deli.sale;

import com.deli.food.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Order {
    private final List<Item> items;
    private final LocalDateTime time;

    public Order() {
        items = new ArrayList<>();
        time = LocalDateTime.now();
    }

    public LocalDateTime getTime() {
        return time;
    }

    //TODO: find a better way to do this that isn't so brittle
    public int getItemCount(String itemType) {
        return switch (itemType.toLowerCase()) {
            case "sandwich" -> (int) items.stream().filter(i -> i instanceof Sandwich).count();
            case "side"     -> (int) items.stream().filter(i -> i instanceof Side).count();
            case "drink"    -> (int) items.stream().filter(i -> i instanceof Drink).count();
            default         -> 0;
        };
    }

    public void addItem(Item i) {
        items.add(i);
    }

    //TODO: format order output for menu
    public void display(boolean showPrice) {
        StringBuilder output = new StringBuilder();
        for (Item i : items) {
            String price = (showPrice ? i.getPrice().toString() : "") + "\n";
            output.append(i.getName()).append(price);
        }
        System.out.println(output);
    }

    public BigDecimal getPrice() {
        return items.stream().reduce(BigDecimal.ZERO, (sum, i) -> sum.add(i.getPrice()), BigDecimal::add);
    }

    public String toReceipt() {
        //Sort all items by internal "priority"
        //Places sandwiches first, then sides, then drinks
        items.sort(Comparator.comparing(Item::getPriority));

        //Use a stream to combine all receipt outputs from each item into one output
        return items.stream().reduce(new StringBuilder(), (output, i) -> output.append(i.toReceipt()).append("\n"), StringBuilder::append).toString();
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
