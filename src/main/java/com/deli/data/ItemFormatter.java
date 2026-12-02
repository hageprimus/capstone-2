package com.deli.data;

public abstract class ItemFormatter {
    private ItemFormatter() {};

    public static String format(String item) {
        String toFormat = item.toLowerCase();
        return switch (toFormat) {
            case "beef" ->              "Roast beef";
            case "mayo" ->              "Mayonnaise";
            case "italian" ->           "Italian dressing";
            case "thousand" ->          "Thousand island dressing";
            case "vinaigrette" ->       "Red wine vinaigrette";
            case "pepper" ->            "Bell pepper";
            case "meat" ->              "Extra meat";
            case "cheese" ->            "Extra cheese";
            case "topping" ->           "Extra free toppings";
            case "sauce" ->             "Extra sauce";
            case "toasted" ->           "Toasted sandwich";
            default ->                  toFormat.substring(0, 1).toUpperCase() + toFormat.substring(1);
        };
    }
}
