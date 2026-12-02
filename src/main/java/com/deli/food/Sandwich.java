package com.deli.food;

import com.deli.DeliData;
import com.deli.ItemFormatter;

import java.math.BigDecimal;
import java.util.*;

public class Sandwich implements Item {
    private String name;
    private String size;
    private String bread;
    private final Map<String, Boolean> meats;
    private final Map<String, Boolean> cheeses;
    private final Map<String, Boolean> toppings;
    private final Map<String, Boolean> sauces;
    private final Map<String, Boolean> extras;

    private enum Prices {
        SMALL(5.50, 1.00, 0.50, 0.75, 0.30),
        MEDIUM(7.00, 2.00, 1.00, 1.50, 0.60),
        LARGE(8.50, 3.00, 1.50, 2.25, 0.90);

        private final double base;
        private final double meat;
        private final double extraMeat;
        private final double cheese;
        private final double extraCheese;

        Prices(double base, double meat, double extraMeat, double cheese, double extraCheese) {
            this.base = base;
            this.meat = meat;
            this.extraMeat = extraMeat;
            this.cheese = cheese;
            this.extraCheese = extraCheese;
        }

        public double getBase() {
            return base;
        }

        public double getMeat() {
            return meat;
        }

        public double getExtraMeat() {
            return extraMeat;
        }

        public double getCheese() {
            return cheese;
        }

        public double getExtraCheese() {
            return extraCheese;
        }
    }

    public Sandwich() {
        this.name = "";
        this.size = "";
        this.bread = "";
        this.meats = mapInitializer(DeliData.MEAT_LIST);
        this.cheeses = mapInitializer(DeliData.CHEESE_LIST);
        this.toppings = mapInitializer(DeliData.TOPPING_LIST);
        this.sauces = mapInitializer(DeliData.SAUCE_LIST);
        this.extras = mapInitializer(DeliData.EXTRA_LIST);
    }

    private static Map<String, Boolean> mapInitializer(String[] itemList, boolean... flags) {
        Map<String, Boolean> items = new HashMap<>();
        for (var i = 0; i < itemList.length; i++)
            items.put(itemList[i], i < flags.length && flags[i]);
        return items;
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

    public String getBread() {
        return bread;
    }

    public void setBread(String bread) {
        this.bread = bread;
    }
    
    public void setMeat(String itemName, boolean flag) {
        meats.replace(itemName, flag);
    }
    
    public boolean getMeat(String itemName) {
        return meats.get(itemName);
    }

    public void setCheese(String itemName, boolean flag) {
        cheeses.replace(itemName, flag);
    }

    public boolean getCheese(String itemName) {
        return cheeses.get(itemName);
    }

    public void setTopping(String itemName, boolean flag) {
        toppings.replace(itemName, flag);
    }

    public boolean getTopping(String itemName) {
        return toppings.get(itemName);
    }

    public void setSauce(String itemName, boolean flag) {
        sauces.replace(itemName, flag);
    }

    public boolean getSauce(String itemName) {
        return sauces.get(itemName);
    }

    public void setExtra(String itemName, boolean flag) {
        extras.replace(itemName, flag);
    }

    public boolean getExtra(String itemName) {
        return extras.get(itemName);
    }
    //endregion

    @Override
    public BigDecimal getPrice() {
        BigDecimal finalPrice = BigDecimal.ZERO;
        try {
            Prices value = Prices.valueOf(getSize().toUpperCase());
            finalPrice = BigDecimal.valueOf(value.getBase());
            for (String meat : meats.keySet()) {
                if (meats.get(meat)) finalPrice = finalPrice.add(BigDecimal.valueOf(value.getMeat()));
            }
            if (getExtra("meat")) finalPrice = finalPrice.add(BigDecimal.valueOf(value.getExtraMeat()));
            for (String cheese : cheeses.keySet()) {
                if (cheeses.get(cheese)) finalPrice = finalPrice.add(BigDecimal.valueOf(value.getCheese()));
            }
            if (getExtra("cheese")) finalPrice = finalPrice.add(BigDecimal.valueOf(value.getExtraCheese()));
            return finalPrice;
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid size data for current sandwich!");
            e.printStackTrace();
        }
        return finalPrice;
    }

    @Override
    public String toString() {
        StringBuilder output = new StringBuilder(getClass().getSimpleName() + "|");
        output.append(getName()).append("|");
        output.append(getSize()).append("|");
        output.append(getBread()).append("|");
        flagOutputIterator(output, meats, DeliData.MEAT_LIST);
        flagOutputIterator(output, cheeses, DeliData.CHEESE_LIST);
        flagOutputIterator(output, toppings, DeliData.TOPPING_LIST);
        flagOutputIterator(output, sauces, DeliData.SAUCE_LIST);
        flagOutputIterator(output, extras, DeliData.EXTRA_LIST);
        return output.toString();
    }

    private void flagOutputIterator(StringBuilder output, Map<String, Boolean> items, String[] itemList) {
        for (String item : items.keySet()) {
            output.append(items.get(item)).append(item.equals(itemList[itemList.length-1]) ? "|" : ",");
        }
    }

    @Override
    public String toReceipt() {
        String topFormat = """
                %s - %s - $%.2f
                %s
                %s
                %s
                %s
                %s
                %s
                %s
                """;
        String meatList = receiptOutputIterator(meats);
        String cheeseList = receiptOutputIterator(cheeses);
        String toppingList = receiptOutputIterator(toppings);
        String sauceList = receiptOutputIterator(sauces);
        String extraMeat = getExtra("meat") ? String.format("Extra meat - $%.2f", Prices.valueOf(getSize().toUpperCase()).extraMeat) : "Standard meat";
        String extraCheese = getExtra("cheese") ? String.format("Extra cheese - $%.2f", Prices.valueOf(getSize().toUpperCase()).extraCheese) : "Standard cheese";
        return String.format(topFormat, getName(), getSize(), getPrice(), getBread(), meatList, cheeseList, toppingList, sauceList, extraMeat, extraCheese);
    }

    private String receiptOutputIterator(Map<String, Boolean> items) {
        StringBuilder output = new StringBuilder();
        for (String item : items.keySet()) {
            if (items.get(item)) output.append(ItemFormatter.format(item)).append("\n");
        }
        return output.toString();
    }
}
