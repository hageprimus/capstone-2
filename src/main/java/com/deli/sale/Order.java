package com.deli.sale;

import com.deli.data.*;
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

    public Item getItem(int index) {
        return items.get(index);
    }

    public void addItem(Item i) {
        items.add(i);
    }

    public void removeItem(Item i) {
        items.remove(i);
    }

    public int getOrderSize() {
        return items.size();
    }

    /**
     * Returns the count of all {@link Item}s in the list {@code items} that match the given class type.
     * @param itemType The {@link Item} class type to search for. If nothing is specified, return the size of the entire order.
     */
    public int getItemCount(String itemType) {
        return switch (itemType.toLowerCase()) {
            case "sandwich" -> (int) items.stream().filter(i -> i instanceof Sandwich).count();
            case "side"     -> (int) items.stream().filter(i -> i instanceof Side).count();
            case "drink"    -> (int) items.stream().filter(i -> i instanceof Drink).count();
            default         -> 0;
        };
    }

    /**
     * Iterates through all {@link Item}s in the list {@code items} and formats their data in a way that is neatly displayable.
     * @param showPrice Define whether to show the actual current price of that item in the display or not.
     */
    public void display(boolean showIndex, boolean showPrice) {
        //If our order is empty, display a special prompt for that, otherwise, begin building order string
        String empty = items.isEmpty() ? DeliData.EMPTY_ORDER_PROMPT : "";
        StringBuilder output = new StringBuilder(empty);

        //Iterate through all items and format their name and price appropriately
        int displayIndex = 1;
        for (Item i : items) {
            //INDEX
            if (showIndex) output.append(displayIndex).append(": ");
            displayIndex++;

            //ITEM
            output.append(i);

            //PRICE
            String price = i.getPrice().compareTo(BigDecimal.ZERO) == 0 ? "FREE" : String.format("$%.2f", i.getPrice());
            if (showPrice) output.append(" - ").append(price);
            output.append("\n");
        }
        //Print the output (duh)
        System.out.println(output);
    }

    /**
     * Get the total price of this {@code Order}.
     * @return Returns the sum of the {@link Item#getPrice()} methods of every Item in the {@code Order}'s list.
     */
    public BigDecimal getPrice() {
        return items.stream().reduce(BigDecimal.ZERO, (sum, i) -> sum.add(i.getPrice()), BigDecimal::add);
    }

    /**
     * Generate an output string that can be printed to an external receipt file.
     * @return Returns the concatenated output of the {@link Item#toReceipt()} methods of every Item in this {@code Order}'s list.
     */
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
