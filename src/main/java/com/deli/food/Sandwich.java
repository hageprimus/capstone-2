package com.deli.food;

import com.deli.data.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class Sandwich extends Item {
    private String bread;
    private final Map<String, Boolean> meats;
    private final Map<String, Boolean> cheeses;
    private final Map<String, Boolean> toppings;
    private final Map<String, Boolean> sauces;
    private final Map<String, Boolean> extras;

    public Sandwich() {
        super();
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
    public String getBread() {
        return bread;
    }

    public void setBread(String bread) {
        this.bread = bread;
    }

    public List<String> getMeats() {
        return meats.keySet().stream().filter(meats::get).collect(Collectors.toCollection(ArrayList::new));
    }

    public boolean getMeat(String itemName) {
        return meats.get(itemName);
    }

    public void setMeat(String itemName, boolean flag) {
        meats.replace(itemName, flag);
    }

    public List<String> getCheeses() {
        return cheeses.keySet().stream().filter(cheeses::get).collect(Collectors.toCollection(ArrayList::new));
    }

    public boolean getCheese(String itemName) {
        return cheeses.get(itemName);
    }

    public void setCheese(String itemName, boolean flag) {
        cheeses.replace(itemName, flag);
    }

    public List<String> getToppings() {
        return toppings.keySet().stream().filter(toppings::get).collect(Collectors.toCollection(ArrayList::new));
    }

    public boolean getTopping(String itemName) {
        return toppings.get(itemName);
    }

    public void setTopping(String itemName, boolean flag) {
        toppings.replace(itemName, flag);
    }

    public List<String> getSauces() {
        return sauces.keySet().stream().filter(sauces::get).collect(Collectors.toCollection(ArrayList::new));
    }

    public boolean getSauce(String itemName) {
        return sauces.get(itemName);
    }

    public void setSauce(String itemName, boolean flag) {
        sauces.replace(itemName, flag);
    }

    public List<String> getExtras() {
        return extras.keySet().stream().filter(extras::get).collect(Collectors.toCollection(ArrayList::new));
    }
    
    public boolean getExtra(String itemName) {
        return extras.get(itemName);
    }

    public void setExtra(String itemName, boolean flag) {
        extras.replace(itemName, flag);
    }
    //endregion

    @Override
    public BigDecimal getPrice() {
        try {
            DeliData.SandwichPrices value = DeliData.SandwichPrices.valueOf(getSize().toUpperCase());
            BigDecimal meatPrice = BigDecimal.valueOf(meats.keySet().stream().filter(meats::get).count()).multiply(BigDecimal.valueOf(value.getMeat()));
            BigDecimal extraMeatPrice = getExtra("meat") ? (BigDecimal.valueOf(value.getExtraMeat())) : BigDecimal.ZERO;
            BigDecimal cheesePrice = BigDecimal.valueOf(cheeses.keySet().stream().filter(cheeses::get).count()).multiply(BigDecimal.valueOf(value.getCheese()));
            BigDecimal extraCheesePrice = getExtra("cheese") ? (BigDecimal.valueOf(value.getExtraCheese())) : BigDecimal.ZERO;
            return BigDecimal.valueOf(value.getBase()).add(meatPrice).add(extraMeatPrice).add(cheesePrice).add(extraCheesePrice);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid size data for sandwich " + this);
            e.printStackTrace();
        }
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        StringBuilder output = new StringBuilder();
        output.append(super.toString());
        String bread = ItemFormatter.format(getBread()) + ", ";
        String meatList = ingredientIterator(getMeats());
        String cheeseList = ingredientIterator(getCheeses());
        String toppingList = ingredientIterator(getToppings());
        String sauceList = ingredientIterator(getSauces());
        String extraList = ingredientIterator(getExtras());
        String fullList = (bread + meatList + cheeseList + toppingList + sauceList + extraList);
        String trimmedList = fullList.substring(0, fullList.length() - 2);  //The last two characters should always be ", " so we can cut them off
        output.append(" - [").append(trimmedList).append("]");
        return output.toString();
    }

    private String ingredientIterator(List<String> list) {
        return list.stream().reduce(new StringBuilder(), (sb, s) -> sb.append(ItemFormatter.format(s)).append(", "), StringBuilder::append).toString();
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
        String extraMeat = getExtra("meat") ?
            String.format("Extra meat - $%.2f", DeliData.SandwichPrices.valueOf(getSize().toUpperCase()).getExtraMeat()) : "Standard meat";
        String extraCheese = getExtra("cheese") ?
            String.format("Extra cheese - $%.2f", DeliData.SandwichPrices.valueOf(getSize().toUpperCase()).getExtraCheese()) : "Standard cheese";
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
