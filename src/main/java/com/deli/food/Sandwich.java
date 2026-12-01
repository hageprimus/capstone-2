package com.deli.food;

import com.deli.ItemFormatter;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class Sandwich implements Item {
    private String name;
    private String size;
    private String bread;
    private final Map<String, Boolean> meats;
    private final Map<String, Boolean> cheeses;
    private final Map<String, Boolean> toppings;
    private final Map<String, Boolean> sauces;
    private final boolean[] extraFlags;

    private static final String[] BREAD_LIST = {"white", "wheat", "rye", "wrap"};
    private static final String[] MEAT_LIST = {"steak", "ham", "salami", "beef", "chicken", "bacon"};
    private static final String[] CHEESE_LIST = {"american", "provolone", "cheddar", "swiss"};
    private static final String[] TOPPING_LIST = {"lettuce", "pepper", "onion", "tomato", "jalapeno", "cucumber", "pickle", "guacamole", "mushroom"};
    private static final String[] SAUCE_LIST = {"mayo", "mustard", "ketchup", "italian", "thousand", "vinaigrette"};
    //If we add another "extra" option we need to update this here AND in the enum
    //This is somewhat brittle unfortunately, but it makes the automatic menu generation easier
    private static final String[] EXTRAS_LIST = {"meat", "cheese", "topping", "sauce", "toasted"};

    private enum ExtraFlags {
        MEAT(0),
        CHEESE(1),
        TOPPING(2),
        SAUCE(3),
        TOASTED(4);
        
        private final int index;
        
        ExtraFlags(int index) {
            this.index = index;
        }
        
        public int getIndex() {
            return index;
        }
    }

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
        this.meats = mapInitializer(MEAT_LIST);
        this.cheeses = mapInitializer(CHEESE_LIST);
        this.toppings = mapInitializer(TOPPING_LIST);
        this.sauces = mapInitializer(SAUCE_LIST);
        this.extraFlags = new boolean[]{false, false, false, false, false};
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

    //TODO: make these braindead specific methods and move all the switch stuff to Menu
    public void setItem(String itemType, String itemName, boolean flag) {
        switch (itemType.toLowerCase()) {
            case "meat" ->      meats.replace(itemName, flag);
            case "cheese" ->    cheeses.replace(itemName, flag);
            case "topping" ->   toppings.replace(itemName, flag);
            case "sauce" ->     sauces.replace(itemName, flag);
            default -> throw new RuntimeException("Invalid item type!");
        }
    }

    public boolean getItem(String itemType, String itemName) {
        switch (itemType.toLowerCase()) {
            case "meat" ->      {return meats.get(itemName);}
            case "cheese" ->    {return cheeses.get(itemName);}
            case "topping" ->   {return toppings.get(itemName);}
            case "sauce" ->     {return sauces.get(itemName);}
            default -> throw new RuntimeException("Invalid item type!");
        }
    }

    public List<String> getItemNames(String itemType) {
        Map<String, Boolean> items;
        switch (itemType.toLowerCase()) {
            case "bread" ->     {return Arrays.stream(BREAD_LIST).collect(Collectors.toCollection(ArrayList::new));}
            case "extra" ->     {return Arrays.stream(EXTRAS_LIST).collect(Collectors.toCollection(ArrayList::new));}
            case "meat" ->      items = meats;
            case "cheese" ->    items = cheeses;
            case "topping" ->   items = toppings;
            case "sauce" ->     items = sauces;
            default -> throw new RuntimeException("Invalid item type!");
        }
        return new ArrayList<>(items.keySet());
    }
    
    public void setExtraFlag(String flagType, boolean flag) {
        try {
            ExtraFlags value = ExtraFlags.valueOf(flagType.toUpperCase());
            extraFlags[value.getIndex()] = flag;
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid flag passed to add extra item!");
            e.printStackTrace();
        }
    }
    
    public boolean isExtraFlag(String flagType) {
        try {
            ExtraFlags value = ExtraFlags.valueOf(flagType.toUpperCase());
            return extraFlags[value.getIndex()];
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid flag passed to add extra item!");
            e.printStackTrace();
        }
        return false;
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
            if (isExtraFlag("meat")) finalPrice = finalPrice.add(BigDecimal.valueOf(value.getExtraMeat()));
            for (String cheese : cheeses.keySet()) {
                if (cheeses.get(cheese)) finalPrice = finalPrice.add(BigDecimal.valueOf(value.getCheese()));
            }
            if (isExtraFlag("cheese")) finalPrice = finalPrice.add(BigDecimal.valueOf(value.getExtraCheese()));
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
        flagOutputIterator(output, meats, MEAT_LIST);
        flagOutputIterator(output, cheeses, CHEESE_LIST);
        flagOutputIterator(output, toppings, TOPPING_LIST);
        flagOutputIterator(output, sauces, SAUCE_LIST);
        for (var i = 0; i < extraFlags.length; i++) {
            output.append(extraFlags[i]).append(i == extraFlags.length-1 ? "|" : ",");
        }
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
        String extraMeat = isExtraFlag("meat") ? String.format("Extra meat - $%.2f", Prices.valueOf(getSize().toUpperCase()).extraMeat) : "Standard meat";
        String extraCheese = isExtraFlag("cheese") ? String.format("Extra cheese - $%.2f", Prices.valueOf(getSize().toUpperCase()).extraCheese) : "Standard cheese";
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
