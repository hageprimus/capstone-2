package com.deli.data;
public abstract class DeliData {
    /**
     * All CONSTANT data for deli items, menu displays, and menu prompts should be contained in this class.
     */
    private DeliData(){}

    //PRICES
    public enum SandwichPrices {
        SMALL(5.50, 1.00, 0.50, 0.75, 0.30),
        MEDIUM(7.00, 2.00, 1.00, 1.50, 0.60),
        LARGE(8.50, 3.00, 1.50, 2.25, 0.90);

        private final double base;
        private final double meat;
        private final double extraMeat;
        private final double cheese;
        private final double extraCheese;

        SandwichPrices(double base, double meat, double extraMeat, double cheese, double extraCheese) {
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
    public enum DrinkPrices {
        SMALL(2.00),
        MEDIUM(2.50),
        LARGE(3.00);

        private final double price;

        DrinkPrices(double price) {
            this.price = price;
        }

        public double getPrice() {
            return price;
        }
    }
    public static final double CHIPS_PRICE = 1.50;

    //INGREDIENT LISTS
    public static final String[] SANDWICH_LIST = {"sizes", "breads", "meats", "cheeses", "toppings", "sauces", "extras"};
    public static final String[] SIZE_LIST = {"small", "medium", "large"};
    public static final String[] SIDE_LIST = {"chips", "au jus", "salsa"};
    public static final String[] BREAD_LIST = {"white", "wheat", "rye", "wrap"};
    public static final String[] MEAT_LIST = {"steak", "ham", "salami", "beef", "chicken", "bacon"};
    public static final String[] CHEESE_LIST = {"american", "provolone", "cheddar", "swiss"};
    public static final String[] TOPPING_LIST = {"lettuce", "pepper", "onion", "tomato", "jalapeno", "cucumber", "pickle", "guacamole", "mushroom"};
    public static final String[] SAUCE_LIST = {"mayo", "mustard", "ketchup", "italian", "thousand", "vinaigrette"};
    public static final String[] EXTRA_LIST = {"meat", "cheese", "topping", "sauce", "toasted"};
    
    //MENU DISPLAY
    public static final String MAIN_MENU =  """
            1 - create new order
            0 - EXIT
            """;;
    public static final String ORDER_MENU = """
            1 - display order
            2 - add sandwich
            3 - add side item
            4 - add drink
            5 - modify existing item
            6 - checkout
            7 - cancel order
            0 - EXIT
            """;
    public static final String MODIFY_MENU = """
            Enter the index of the item you would like to modify or remove.
            Press 0 to return to the order menu.
            """;
    public static final String CHECKOUT_MENU = "time to eat";
    public static final String EXIT_MENU = "i am devastated to hear this goodbye everybody";
    
    //MENU PROMPTS
    public static final String SIZE_SANDWICH_PROMPT = "how big";
    public static final String BREAD_PROMPT  = "bread";
    public static final String MEAT_PROMPT = "meat";
    public static final String CHEESE_PROMPT = "cheese";
    public static final String TOPPING_PROMPT = "topping";
    public static final String SAUCE_PROMPT  = "sauce";
    public static final String EXTRAS_PROMPT = "extras";
    public static final String SIZE_DRINK_PROMPT = "";
    public static final String NAME_DRINK_PROMPT  = "";
    public static final String SIDE_PROMPT  = "";
    public static final String REMOVE_ITEM_PROMPT = "press y/n to remove the displayed item";
    public static final String REMOVE_SANDWICH_PROMPT = "1 to modify the sandwich 2 to just remove it";
    public static final String MODIFY_SANDWICH_PROMPT = "pick which part of the sandwich to modify";
    public static final String MODIFY_INGREDIENT_PROMPT = "pick which ingredient to change";

    //MENU ERRORS
    public static final String INVALID_MENU_INPUT = "Invalid menu input!";
    public static final String INVALID_SIZE_INPUT = "Please enter a valid size input!";
    public static final String INVALID_BREAD_INPUT = "pick right bread";
    public static final String INVALID_SANDWICH_INPUT = "Please enter ingredient numbers separated with commas!";
    public static final String INVALID_SIDE_INPUT = "that's not chips";
    public static final String CANCEL_ORDER_PROMPT = "ok damn";
    public static final String EMPTY_ORDER_PROMPT = "No items currently in order.";

    //OUTPUT
    public static final String OUTPUT_SUCCESS = "receipt printed";
    public static final String OUTPUT_FAILED = "oops";
}
