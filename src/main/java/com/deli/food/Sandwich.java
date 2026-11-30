package com.deli.food;

import java.math.BigDecimal;
import java.util.InputMismatchException;

public class Sandwich implements Item {
    private String name;
    private String size;
    private String breadType;
    private String meatType;
    private String cheeseType;
    private String sauceType;
    private boolean extraMeat;
    private boolean extraCheese;

    private enum SANDWICH_PRICE {
        SMALL(5.50),
        MEDIUM(7.00),
        LARGE(8.50);

        private final double price;

        SANDWICH_PRICE(double price) {
            this.price = price;
        }

        public double getPrice() {
            return price;
        }
    };

    public Sandwich() {
        this.name = "";
        this.size = "";
        this.breadType = "";
        this.meatType = "";
        this.cheeseType = "";
        this.sauceType = "";
        this.extraMeat = false;
        this.extraCheese = false;
    }

    public Sandwich(String name, String size, String breadType, String meatType, String cheeseType, String sauceType, boolean extraMeat, boolean extraCheese) {
        this.name = name;
        this.size = size;
        this.breadType = breadType;
        this.meatType = meatType;
        this.cheeseType = cheeseType;
        this.sauceType = sauceType;
        this.extraMeat = extraMeat;
        this.extraCheese = extraCheese;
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

    public String getBreadType() {
        return breadType;
    }

    public void setBreadType(String breadType) {
        this.breadType = breadType;
    }

    public String getMeatType() {
        return meatType;
    }

    public void setMeatType(String meatType) {
        this.meatType = meatType;
    }

    public String getCheeseType() {
        return cheeseType;
    }

    public void setCheeseType(String cheeseType) {
        this.cheeseType = cheeseType;
    }

    public String getSauceType() {
        return sauceType;
    }

    public void setSauceType(String sauceType) {
        this.sauceType = sauceType;
    }

    public void setExtraMeat(boolean extraMeat) {
        this.extraMeat = extraMeat;
    }

    public boolean isExtraMeat() {
        return extraMeat;
    }

    public void setExtraCheese(boolean extraCheese) {
        this.extraCheese = extraCheese;
    }

    public boolean isExtraCheese() {
        return extraCheese;
    }
    //endregion

    @Override
    public BigDecimal getPrice() {
        switch (size.toLowerCase()) {
            case "small" -> {
                return BigDecimal.valueOf(Sandwich.SANDWICH_PRICE.SMALL.getPrice());
            }
            case "medium" -> {
                return BigDecimal.valueOf(Sandwich.SANDWICH_PRICE.MEDIUM.getPrice());
            }
            case "large" -> {
                return BigDecimal.valueOf(Sandwich.SANDWICH_PRICE.LARGE.getPrice());
            }
            default -> {
                throw new InputMismatchException();
            }
        }
    }

    @Override
    public String toString() {
        return "Sandwich{" +
                "name='" + name + '\'' +
                ", size='" + size + '\'' +
                ", breadType='" + breadType + '\'' +
                ", meatType='" + meatType + '\'' +
                ", cheeseType='" + cheeseType + '\'' +
                ", sauceType='" + sauceType + '\'' +
                ", extraMeat=" + extraMeat +
                ", extraCheese=" + extraCheese +
                '}';
    }

    @Override
    public String toReceipt() {
        return "";
    }
}
