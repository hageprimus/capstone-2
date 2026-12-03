package com.deli.food;

import com.deli.data.ItemFormatter;

import java.math.BigDecimal;

public abstract class Item implements Comparable<Item> {
    private String name;
    private String size;
    private int priority;

    public Item(int priority) {
        this.name = "";
        this.size = "";
        this.priority = priority;
    }

    //region Getters/Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }
    //endregion

    /**
     * All {@link Item}s should implement this method in order to have a way to generate their price data.
     * @return Should be a class-specific implementation that sums all necessary data to calculate the price of the item.
     */
    public abstract BigDecimal getPrice();

    /**
     * All {@link Item}s should implement this method in order to have a way to generate their receipt output.
     * @return Should be a class-specific implementation that concatenates all necessary {@link String} data to be displayed in an external receipt file.
     */
    public abstract String toReceipt();

    @Override
    public int compareTo(Item i) {
        if (i.getPriority() > this.getPriority()) {
            return -1;
        } else if (i.getPriority() < this.getPriority()) {
            return 1;
        } else {
            return (i.getPrice().compareTo(this.getPrice()));
        }
    }

    @Override
    public String toString() {
        StringBuilder output = new StringBuilder();
        output.append(ItemFormatter.format(getName()));
        String size = getSize().isBlank() ? "" : " - " + ItemFormatter.format(getSize());
        output.append(size);
        return output.toString();
    }
}
