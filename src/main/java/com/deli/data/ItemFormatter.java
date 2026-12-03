package com.deli.data;

public abstract class ItemFormatter {
    private ItemFormatter(){}

    public static String format(String item) {
        String toFormat = item.toLowerCase();
        return switch (toFormat) {
            case "beef" ->              "Roast beef";
            case "mayo" ->              "Mayonnaise";
            case "greens" ->            "Bitter greens";
            case "italian" ->           "Italian dressing";
            case "thousand" ->          "Thousand island dressing";
            case "vinaigrette" ->       "Red wine vinaigrette";
            case "pepper" ->            "Bell pepper";
            case "whiz" ->              "Cheese whiz";
            case "jalapeno" ->          "Jalapeño";
            case "meat" ->              "Extra meat";
            case "cheese" ->            "Extra cheese";
            case "topping" ->           "Extra free toppings";
            case "sauce" ->             "Extra sauce";
            case "toasted" ->           "Toasted sandwich";
            case "sizes" ->             "Modify size";
            case "breads" ->            "Modify bread";
            case "meats" ->             "Modify meats";
            case "cheeses" ->           "Modify cheeses";
            case "toppings" ->          "Modify free toppings";
            case "sauces" ->            "Modify sauces";
            case "extras" ->            "Modify extra addons";
            case "blt" ->               "BLT";
            case "cheesesteak" ->       "Philly cheesesteak";
            case "chopped" ->           "Chopped cheese";
            case "dip" ->               "French dip";
            default ->                  toFormat.substring(0, 1).toUpperCase() + toFormat.substring(1);
        };
    }
}
