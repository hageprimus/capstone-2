package com.deli.food;

import com.deli.data.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Sandwich extends Item {
    private String bread;
    private final boolean isSignature;
    private final Map<String, Boolean> meats;
    private final Map<String, Boolean> cheeses;
    private final Map<String, Boolean> toppings;
    private final Map<String, Boolean> sauces;
    private final Map<String, Boolean> extras;

    public Sandwich() {
        super(0);
        this.bread = "";
        this.isSignature = false;
        this.meats = mapInitializer(DeliData.MEAT_LIST);
        this.cheeses = mapInitializer(DeliData.CHEESE_LIST);
        this.toppings = mapInitializer(DeliData.TOPPING_LIST);
        this.sauces = mapInitializer(DeliData.SAUCE_LIST);
        this.extras = mapInitializer(DeliData.EXTRA_LIST);
    }

    //Full constructor for signature sandwiches
    public Sandwich(String name, String size, String bread, boolean isSignature) {
        super(name, size, 0);
        this.bread = bread;
        this.isSignature = isSignature;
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

    public boolean isSignature() {
        return isSignature;
    }

    public List<String> getMeats() {
        return meats.keySet().stream().filter(meats::get).collect(Collectors.toCollection(ArrayList::new));
    }
    
    public int getMeatCount() {
        return (int) meats.keySet().stream().filter(meats::get).count();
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

    public int getCheeseCount() {
        return (int) cheeses.keySet().stream().filter(cheeses::get).count();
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
    
    public int getToppingCount() {
        return (int) toppings.keySet().stream().filter(toppings::get).count();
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

    public int getSauceCount() {
        return (int) sauces.keySet().stream().filter(sauces::get).count();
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

    public int getExtraCount() {
        return (int) extras.keySet().stream().filter(extras::get).count();
    }

    public boolean getExtra(String itemName) {
        return extras.get(itemName);
    }

    public void setExtra(String itemName, boolean flag) {
        extras.replace(itemName, flag);
    }
    //endregion
    
    /**
     * Helper method to flag a signature {@code Sandwich} as modified by a customer.
     */
    public void setModified() {
        if (isSignature() && !getName().toLowerCase().contains("modified"))
            setName(ItemFormatter.format(getName()) + " (modified)");
    }

    @Override
    public BigDecimal getPrice() {
        try {
            DeliData.SandwichPrices value = DeliData.SandwichPrices.valueOf(getSize().toUpperCase());
            return BigDecimal.valueOf(value.getBase()).add(getMeatPrice()).add(getExtraPrice("meat", value::getExtraMeat))
                                    .add(getCheesePrice()).add(getExtraPrice("cheese", value::getExtraCheese));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid size data for sandwich " + this);
            e.printStackTrace();
        }
        return BigDecimal.ZERO;
    }

    /**
     * Helper methods to retrieve price data from {@link DeliData}.
     */
    public BigDecimal getMeatPrice() {
        DeliData.SandwichPrices value = DeliData.SandwichPrices.valueOf(getSize().toUpperCase());
        return BigDecimal.valueOf(meats.keySet().stream().filter(meats::get).count()).multiply(BigDecimal.valueOf(value.getMeat()));
    }
    public BigDecimal getCheesePrice() {
        DeliData.SandwichPrices value = DeliData.SandwichPrices.valueOf(getSize().toUpperCase());
        return BigDecimal.valueOf(cheeses.keySet().stream().filter(cheeses::get).count()).multiply(BigDecimal.valueOf(value.getCheese()));
    }
    public BigDecimal getExtraPrice(String type, Supplier<Double> price) {
        return getExtra(type) ? (BigDecimal.valueOf(price.get())) : BigDecimal.ZERO;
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
        output.append(" - [").append(fullList, 0, Math.max(0, fullList.length() - 2)).append("]");   //The last two characters should always be ", " so we can cut them off
        return output.toString();
    }

    @Override
    public String toReceipt() {
        StringBuilder output = new StringBuilder();
        DeliData.SandwichPrices value = DeliData.SandwichPrices.valueOf(getSize().toUpperCase());
        
        //Output as Size + Sandwich unless it's a signature, then just use the name
        String name = getName().toLowerCase().contains("sandwich") ? ItemFormatter.format(getSize()) + " Sandwich" : ItemFormatter.format(getName());
        String size = isSignature() ? " - " + ItemFormatter.format(getSize()) : "";
        output.append(name).append(size).append("\n");

        //List ingredients in order and include pricing as necessary
        output.append("\t").append(ItemFormatter.format(getBread())).append("\n");
        appendIngredientList(output, getMeats());
        output.append("\t\t").append(String.format("$%.2f", getMeatPrice())).append("\n");
        appendIngredientList(output, getCheeses());
        output.append("\t\t").append(String.format("$%.2f", getCheesePrice())).append("\n");
        appendIngredientList(output, getToppings());
        appendIngredientList(output, getSauces());

        //Do extras manually for formatting reasons
        if (getExtra("meat"))       output.append("\t").append(String.format("Extra meat: $%.2f", getExtraPrice("meat", value::getExtraMeat))).append("\n");
        if (getExtra("cheese"))     output.append("\t").append(String.format("Extra cheese: $%.2f", getExtraPrice("cheese", value::getExtraCheese))).append("\n");
        if (getExtra("topping"))    output.append("\t").append(ItemFormatter.format("topping")).append("\n");
        if (getExtra("sauce"))      output.append("\t").append(ItemFormatter.format("sauce")).append("\n");
        if (getExtra("toasted"))    output.append("\t").append(ItemFormatter.format("toasted")).append("\n");
        output.append("\t").append(String.format("TOTAL SANDWICH PRICE: $%.2f", getPrice()));

        return output.toString();
    }

    /**
     * Helper methods for {@link String} output.
     */
    private String ingredientIterator(List<String> list) {
        return list.stream().reduce(new StringBuilder(), (sb, s) -> sb.append(ItemFormatter.format(s)).append(", "), StringBuilder::append).toString();
    }
    private void appendIngredientList(StringBuilder output, List<String> list) {
        String listOutput = ingredientIterator(list);
        output.append("\t").append(listOutput, 0, Math.max(0, listOutput.length() - 2)).append("\n");
    }
}
