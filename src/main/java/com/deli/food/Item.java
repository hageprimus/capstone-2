package com.deli.food;

import com.deli.data.ItemFormatter;

import java.math.BigDecimal;

public abstract class Item {
    private String name;
    private String size;

    public Item() {
        this.name = "";
        this.size = "";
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

    /**
     * All {@link Item}s should implement this method and override it as necessary to define their priority in an {@link com.deli.sale.Order} class.
     * @return Returns the {@link Item}'s priority as an {@link Integer}. Higher integers correspond to a LOWER priority when output to a receipt.
     */
    public int getPriority() {
        return 0;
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
