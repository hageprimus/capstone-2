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
    public static final double FRUIT_PRICE = 2.00;

    //INGREDIENT LISTS
    public static final String[] SANDWICH_LIST = {"sizes", "breads", "meats", "cheeses", "toppings", "sauces", "extras"};
    public static final String[] SIGNATURE_LIST = {"blt", "cheesesteak", "chopped", "dip"};
    public static final String[] SIZE_LIST = {"small", "medium", "large"};
    public static final String[] SIDE_LIST = {"chips", "fruit", "au jus", "salsa"};
    public static final String[] BREAD_LIST = {"white", "wheat", "rye", "sourdough", "wrap"};
    public static final String[] MEAT_LIST = {"steak", "ham", "salami", "beef", "chicken", "bacon"};
    public static final String[] CHEESE_LIST = {"american", "provolone", "cheddar", "swiss", "munster", "pepper jack", "whiz"};
    public static final String[] TOPPING_LIST = {"lettuce", "tomato", "pepper", "onion", "jalapeno", "cucumber", "pickle", "mushroom", "greens"};
    public static final String[] DRINK_LIST = {"water", "tea", "coffee", "cola", "orange soda", "root beer"};
    public static final String[] SAUCE_LIST = {"mayo", "mustard", "ketchup", "italian", "thousand", "vinaigrette", "guacamole"};
    public static final String[] EXTRA_LIST = {"meat", "cheese", "topping", "sauce", "toasted"};
    
    //MENU DISPLAY
    public static final String MAIN_MENU =  """
              ____  _____ _     ___     _                \s
             |  _ \\| ____| |   |_ _|___(_) ___  _   _ ___\s
             | | | |  _| | |    | |/ __| |/ _ \\| | | / __|
             | |_| | |___| |___ | | (__| | (_) | |_| \\__ \\
             |____/|_____|_____|___\\___|_|\\___/ \\__,_|___/
            
            1 - Create a new order.
            0 - EXIT
            """;
    public static final String ORDER_MENU = """
               ___  ____  ____  _____ ____ \s
              / _ \\|  _ \\|  _ \\| ____|  _ \\\s
             | | | | |_) | | | |  _| | |_) |
             | |_| |  _ <| |_| | |___|  _ <\s
              \\___/|_| \\_\\____/|_____|_| \\_\\
            
            1 - Display the current order.
            2 - Add a sandwich.
            3 - Add a signature sandwich with pre-defined ingredients.
            4 - Add a side item.
            5 - Add a drink.
            6 - Modify an item in the current order.
            7 - Check out the current order.
            8 - Cancel the current order.
            0 - EXIT
            """;
    public static final String MODIFY_MENU = """
              __  __  ___  ____ ___ _______   __
             |  \\/  |/ _ \\|  _ \\_ _|  ___\\ \\ / /
             | |\\/| | | | | | | | || |_   \\ V /\s
             | |  | | |_| | |_| | ||  _|   | | \s
             |_|  |_|\\___/|____/___|_|     |_| \s
            
            Enter the index of the item you would like to modify or remove.
            Press 0 to return to the order menu.
            """;
    public static final String CHECKOUT_MENU = """
               ____ _   _ _____ ____ _  __      ___  _   _ _____\s
              / ___| | | | ____/ ___| |/ /     / _ \\| | | |_   _|
             | |   | |_| |  _|| |   | ' /_____| | | | | | | | | \s
             | |___|  _  | |__| |___| . \\_____| |_| | |_| | | | \s
              \\____|_| |_|_____\\____|_|\\_\\     \\___/ \\___/  |_| \s
            
            1 - Confirm the displayed order.
            2 - Cancel the displayed order and start a new one.
            0 - Return to the order menu.
            """;
    public static final String EXIT_MENU = """
              _____ _                 _                        _\s
             |_   _| |__   __ _ _ __ | | __  _   _  ___  _   _| |
               | | | '_ \\ / _` | '_ \\| |/ / | | | |/ _ \\| | | | |
               | | | | | | (_| | | | |   <  | |_| | (_) | |_| |_|
               |_| |_| |_|\\__,_|_| |_|_|\\_\\  \\__, |\\___/ \\__,_(_)
                                             |___/              \s
            """;
    
    //MENU PROMPTS
    public static final String SIZE_SANDWICH_PROMPT = "Please select a size for your sandwich.";
    public static final String SIGNATURE_PROMPT = "Please select a signature sandwich to add to your order.";
    public static final String BREAD_PROMPT  = "Please select the bread for your sandwich.";
    public static final String MEAT_PROMPT = """
        Please enter each meat that you would like on your sandwich, as a comma-separated list.
        EXAMPLE: 1, 3, 5
        Press ENTER or type "SKIP" to skip adding any of this ingredient category.
        """;
    public static final String CHEESE_PROMPT = """
        Please enter each cheese that you would like on your sandwich, as a comma-separated list.
        EXAMPLE: 1, 3, 5
        Press ENTER or type "SKIP" to skip adding any of this ingredient category.
        """;
    public static final String TOPPING_PROMPT = """
        Please enter each free topping that you would like on your sandwich, as a comma-separated list.
        EXAMPLE: 1, 3, 5
        Press ENTER or type "SKIP" to skip adding any of this ingredient category.
        """;
    public static final String SAUCE_PROMPT  = """
        Please enter each sauce that you would like on your sandwich, as a comma-separated list.
        EXAMPLE: 1, 3, 5
        Press ENTER or type "SKIP" to skip adding any of this ingredient category.
        """;
    public static final String EXTRAS_PROMPT = """
        Please set each extra addon that you would like on your sandwich, as a comma-separated list.
        EXAMPLE: 1, 3, 5
        Press ENTER or type "SKIP" to skip adding any of this ingredient category.
        """;
    public static final String SIZE_DRINK_PROMPT = "Please select a size for your drink.";
    public static final String NAME_DRINK_PROMPT  = "Please select what kind of drink you would like.";
    public static final String SIDE_PROMPT  = """
        Please select which side you would like to add. Some sides incur an additional cost.
        """;
    public static final String REMOVE_ITEM_PROMPT = """
        Press Y to remove the displayed item from the order.
        Press N to return to the previous menu.
        """;
    public static final String REMOVE_SANDWICH_PROMPT = """
        Press 1 to modify the actual components of the displayed sandwich.
        Press 2 to simply remove the entire sandwich from the order.
        Press 0 to return to the previous menu.
        """;
    public static final String MODIFY_SANDWICH_PROMPT = "Please select which component of the sandwich to modify.";
    public static final String MODIFY_INGREDIENT_PROMPT = "Please select which specific ingredient or addon to remove from the sandwich.";
    public static final String MODIFY_SIGNATURE_PROMPT = """
        Press Y if you would like to modify this signature sandwich in more detail.
        Press N if you would just like to select the size of the sandwich and continue your order.
        """;

    //MENU ERRORS
    public static final String INVALID_MENU_INPUT = "Invalid menu input!";
    public static final String INVALID_SIZE_INPUT = "Please enter a valid size input!";
    public static final String INVALID_BREAD_INPUT = "Please enter a valid bread input!";
    public static final String INVALID_SANDWICH_INPUT = "Please enter ingredient numbers separated with commas!";
    public static final String INVALID_SIDE_INPUT = "Please enter a valid side input!";
    public static final String INVALID_DRINK_INPUT = "Please enter a valid drink input!";
    public static final String EMPTY_INGREDIENT_PROMPT = "There are no ingredients or addons in this category on this sandwich.";
    public static final String CANCEL_ORDER_PROMPT = "Order has been cancelled and all items have been cleared.";
    public static final String EMPTY_ORDER_PROMPT = "No items currently in order.";

    //OUTPUT
    public static final String OUTPUT_PATH = "src/main/receipts/";
    public static final String OUTPUT_SUCCESS = "Receipt printed successfully!";
    public static final String OUTPUT_FAILED = "An error has occurred when attempting to print your receipt. Please try again.";
}
