package com.deli.sale;

import com.deli.data.*;
import com.deli.food.*;
import com.deli.food.signature.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public abstract class Menu  {
    //Track the menu state and current order throughout the class
    private static MenuState state = MenuState.HOME;
    private static Order current = new Order();

    //STATIC CONSTANTS
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final boolean DEBUG = true;
    //Make these static constants since they're used in 2 methods
    private static final String SIZE_SANDWICH_SELECTION = generatePrompt(DeliData.SIZE_LIST, DeliData.SIZE_SANDWICH_PROMPT);
    private static final String BREAD_SELECTION = generatePrompt(DeliData.BREAD_LIST, DeliData.BREAD_PROMPT);

    private enum MenuState {
        HOME,
        ORDER,
        SANDWICH,
        SIGNATURE,
        SIDE,
        DRINK,
        MODIFY,
        CHECKOUT,
    }

    private Menu(){}

    /**
     * Runner method to be called in {@link com.deli.Main}.
     */
    public static void run() {
        //Initialize menu variables
        boolean complete = false;
        String userInput;
        int command;

        //Menu state tree
        do {
            switch (state) {
                case HOME -> {
                    userInput = getInput(DeliData.MAIN_MENU);
                    try {
                        command = Integer.parseInt(userInput);
                        switch (command) {
                            case 1 ->   state = MenuState.ORDER;
                            case 0 ->   {
                                complete = true;
                                exit();
                            }
                            default ->  throw new Exception(DeliData.INVALID_MENU_INPUT);
                        }
                    } catch (Exception e) {
                        System.out.println(DeliData.INVALID_MENU_INPUT);
                        if (DEBUG) e.printStackTrace();
                    }
                }
                case ORDER -> {
                    userInput = getInput(DeliData.ORDER_MENU);
                    try {
                        command = Integer.parseInt(userInput);
                        switch (command) {
                            case 1 ->   current.display(false, false);
                            case 2 ->   state = MenuState.SANDWICH;
                            case 3 ->   state = MenuState.SIGNATURE;
                            case 4 ->   state = MenuState.SIDE;
                            case 5 ->   state = MenuState.DRINK;
                            case 6 ->   state = MenuState.MODIFY;
                            case 7 ->   state = MenuState.CHECKOUT;
                            case 8 ->   {
                                System.out.println(DeliData.CANCEL_ORDER_PROMPT);
                                current = new Order();
                                state = MenuState.HOME;
                            }
                            case 0 ->   {
                                complete = true;
                                exit();
                            }
                            default ->  throw new Exception(DeliData.INVALID_MENU_INPUT);
                        }
                    } catch (Exception e) {
                        System.out.println(DeliData.INVALID_MENU_INPUT);
                        if (DEBUG) e.printStackTrace();
                    }
                }
                case SANDWICH -> addSandwich();
                case SIGNATURE -> addSignatureSandwich();
                case SIDE -> addSide();
                case DRINK -> addDrink();
                case MODIFY -> {
                    current.display(true, true);
                    if (current.getOrderSize() > 0) {
                        userInput = getInput(DeliData.MODIFY_MENU);
                        try {
                            command = Integer.parseInt(userInput);
                            if (command == 0) {
                                state = MenuState.ORDER;
                            } else {
                                if (command <= current.getOrderSize()) {
                                    modifyOrder(current.getItem(command - 1));
                                } else {
                                    throw new InputMismatchException(DeliData.INVALID_MENU_INPUT);
                                }
                            }
                        } catch (Exception e) {
                            System.out.println(DeliData.INVALID_MENU_INPUT);
                            if (DEBUG) e.printStackTrace();
                        }
                    } else {
                        state = MenuState.ORDER;
                    }
                }
                case CHECKOUT -> checkout();
            }
        } while (!complete);
    }

    /**
     * Adds a new {@link Sandwich} to the {@code current} {@link Order}.
     * All menu fields are automatically populated based on the lists of possible ingredients in {@link DeliData}.
     * The user must supply a comma-separated input for the parameters stored in {@link HashMap}s inside {@link Sandwich}.
     * User input is repeated until a valid input is received.
     */
    private static void addSandwich(Sandwich... s) {
        //Make new sandwich, or use one passed into this method (for signatures)
        Sandwich newSand = s.length > 0 ? s[0] : new Sandwich();

        //Create selection prompts
        String meatSelection = generatePrompt(DeliData.MEAT_LIST, DeliData.MEAT_PROMPT);
        String cheeseSelection = generatePrompt(DeliData.CHEESE_LIST, DeliData.CHEESE_PROMPT);
        String toppingSelection = generatePrompt(DeliData.TOPPING_LIST, DeliData.TOPPING_PROMPT);
        String sauceSelection = generatePrompt(DeliData.SAUCE_LIST, DeliData.SAUCE_PROMPT);
        String extraSelection = generatePrompt(DeliData.EXTRA_LIST, DeliData.EXTRAS_PROMPT);

        //Prompt user to build sandwich
        //NAME
        if (!newSand.isSignature()) newSand.setName("Sandwich " + (current.getItemCount("sandwich") + 1));
        addItemParameter(newSand, SIZE_SANDWICH_SELECTION, DeliData.INVALID_SIZE_INPUT, DeliData.SIZE_LIST, newSand::setSize);
        addItemParameter(newSand, BREAD_SELECTION, DeliData.INVALID_BREAD_INPUT, DeliData.BREAD_LIST, newSand::setBread);
        addListOfSandwichItems(newSand, meatSelection, "meat", DeliData.MEAT_LIST);
        addListOfSandwichItems(newSand, cheeseSelection, "cheese", DeliData.CHEESE_LIST);
        addListOfSandwichItems(newSand, toppingSelection, "topping", DeliData.TOPPING_LIST);
        addListOfSandwichItems(newSand, sauceSelection, "sauce", DeliData.SAUCE_LIST);
        addListOfSandwichItems(newSand, extraSelection, "extra", DeliData.EXTRA_LIST);

        //Add the final sandwich to our order, then send us back to the order menu
        current.addItem(newSand);
        state = MenuState.ORDER;
    }

    /**
     * Adds a new signature {@link Sandwich} to the {@code current} {@link Order}.
     * All menu fields are automatically populated based on the lists of possible sandwiches in {@link DeliData}.
     * User input is repeated until a valid input is received.
     */
    //This was added pretty late and this functionality is pretty brittle compared to the rest of the implementation, unfortunately
    private static void addSignatureSandwich() {
        //Make new sandwich
        Sandwich newSand = null;
        String sandType = "";

        //Generate menu that displays the default ingredients on each signature sandwich
        String[] sigList = DeliData.SIGNATURE_LIST;
        StringBuilder output = new StringBuilder(DeliData.SIGNATURE_PROMPT + "\n");
        for (var i = 0; i < sigList.length; i++) {
            Sandwich temp = createSignatureSandwich(sigList[i]);
            output.append(i+1).append(" - ").append(temp).append("\n");
        }
        String signatureSelection = output.toString();

        //Prompt user to pick a sandwich
        boolean validSand = false;
        do {
            String userInput = getInput(signatureSelection);
            try {
                for (var j = 0; j < sigList.length; j++) {
                    if (Integer.parseInt(userInput.trim())-1 == j) {
                        validSand = true;
                        sandType = sigList[j];
                        newSand = createSignatureSandwich(sigList[j]);
                        break;
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println(DeliData.INVALID_MENU_INPUT);
                if (DEBUG) e.printStackTrace();
            }
        } while (!validSand);

        //Ask the user if they would like to add more to this signature sandwich, otherwise, just set the size
        assert newSand != null;
        boolean validMod = false;
        do {
            String userInput = getInput(DeliData.MODIFY_SIGNATURE_PROMPT);
            if (userInput.equalsIgnoreCase("y") || userInput.equalsIgnoreCase("n")) {
                if (userInput.equalsIgnoreCase("y")) {
                    newSand.setModified();
                    addSandwich(newSand);
                } else {
                    addItemParameter(newSand, SIZE_SANDWICH_SELECTION, DeliData.INVALID_SIZE_INPUT, DeliData.SIZE_LIST, newSand::setSize);
                    current.addItem(newSand);
                }
                validMod = true;
            }

        } while (!validMod);

        //If it's a French dip, automatically add au jus to the order
        if (sandType.equalsIgnoreCase("dip")) {
            Side jus = new Side();
            jus.setName("au jus");
            current.addItem(jus);
        }

        //Return to the order menu
        state = MenuState.ORDER;
    }

    /**
     * Helper method for creating a new signature {@link Sandwich} based on the given {@link String} type.
     * @param type The type of signature {@link Sandwich} to create. Throws an exception if the type is not found in the list.
     */
    private static Sandwich createSignatureSandwich(String type) {
        return switch (type) {
            case "blt" ->            new BLT();
            case "cheesesteak" ->    new Cheesesteak();
            case "chopped" ->        new ChoppedCheese();
            case "dip" ->            new FrenchDip();
            default -> throw new IllegalStateException(DeliData.INVALID_SANDWICH_INPUT);
        };
    }


    /**
     * Adds a new {@link Side} to the {@code current} {@link Order}.
     * All menu fields are automatically populated based on the list of possible sides in {@link DeliData}.
     * User input is repeated until a valid input is received.
     */
    private static void addSide() {
        //Initialize new side
        Side newSide = new Side();

        //Create selection prompts
        String sideSelection = generatePrompt(DeliData.SIDE_LIST, DeliData.SIDE_PROMPT);
        addItemParameter(newSide, sideSelection, DeliData.INVALID_SIDE_INPUT, DeliData.SIDE_LIST, newSide::setName);

        //Set price if necessary
        switch (newSide.getName().toLowerCase()) {
            case "chips"    -> newSide.setPrice(BigDecimal.valueOf(DeliData.CHIPS_PRICE));
            case "fruit"    -> newSide.setPrice(BigDecimal.valueOf(DeliData.FRUIT_PRICE));
            default         -> newSide.setPrice(BigDecimal.ZERO);
        }

        //Add the final side to our order, then send us back to the order menu
        current.addItem(newSide);
        state = MenuState.ORDER;
    }

    /**
     * Adds a new {@link Drink} to the {@code current} {@link Order}.
     * All menu fields are automatically populated based on the list of possible drinks and their sizes in {@link DeliData}.
     * User input is repeated until a valid input is received.
     */
    private static void addDrink() {
        //Make new drink
        Drink newDrink = new Drink();

        //Create selection prompts
        String drinkSelection = generatePrompt(DeliData.DRINK_LIST, DeliData.NAME_DRINK_PROMPT);
        String sizeSelection = generatePrompt(DeliData.SIZE_LIST, DeliData.SIZE_DRINK_PROMPT);

        //Add parameter
        addItemParameter(newDrink, drinkSelection, DeliData.INVALID_DRINK_INPUT,  DeliData.DRINK_LIST, newDrink::setName);
        addItemParameter(newDrink, sizeSelection, DeliData.INVALID_SIZE_INPUT, DeliData.SIZE_LIST, newDrink::setSize);

        //Add the final drink to our order, then send us back to the order menu
        current.addItem(newDrink);
        state = MenuState.ORDER;
    }

    /**
     * Allows the user to modify their {@code current} {@link Order}.
     * If the item chosen to be modified is a {@link Sandwich}, then the user is sent to a lower level method {@link modifySandwich} to continue that process.
     * Non-{@link Sandwich} {@link Item}s cannot have their internal parameters modified here - the user must delete and re-create the {@link Item} in order to give it new parameters.
     * User input is repeated until a valid input is received.
     * @param i The Item to modify inside the {@code current} {@link Order}.
     */
    private static void modifyOrder(Item i) {
        boolean remove = !(i instanceof Sandwich);
        //Partial sub-menu for handling sandwiches specifically
        if (i instanceof Sandwich) {
            boolean valid = false;
            do {
                String userInput = getInput(DeliData.REMOVE_SANDWICH_PROMPT);
                try {
                    int command = Integer.parseInt(userInput);
                    switch (command) {
                        case 1 ->   modifySandwich((Sandwich) i);
                        case 2 ->   remove = true;
                    }
                    valid = true;
                } catch (IllegalArgumentException e) {
                    System.out.println(DeliData.INVALID_MENU_INPUT);
                    if (DEBUG) e.printStackTrace();
                }
            } while (!valid);
        }

        //Remove any item
        if (remove) {
            boolean valid = false;
            do {
                System.out.println(i);
                String userInput = getInput(DeliData.REMOVE_ITEM_PROMPT);
                try {
                    if (userInput.equalsIgnoreCase("y") || userInput.equalsIgnoreCase("n")) {
                        if (userInput.equalsIgnoreCase("y")) current.removeItem(i);
                        valid = true;
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println(DeliData.INVALID_MENU_INPUT);
                    if (DEBUG) e.printStackTrace();
                }
            } while (!valid);
        }
    }

    /**
     * Allows the user to modify the given {@link Sandwich}.
     * The user is allowed to redefine any of the parameters of the given {@link Sandwich},
     * though all ingredient flags must be changed one by one instead of via a comma-separated input.
     * User input is repeated until a valid input is received.
     * @param s The {@link Sandwich} to modify.
     */
    private static void modifySandwich(Sandwich s) {
        //Initial variables
        String category = "";
        String[] categories = DeliData.SANDWICH_LIST;
        List<String> itemList = new ArrayList<>();

        //Figure out what part of the sandwich we're changing
        String categorySelection = generatePrompt(categories, DeliData.MODIFY_SANDWICH_PROMPT);
        boolean validCat = false;
        do {
            String userInput = getInput(categorySelection);
            try {
                for (var j = 0; j < categories.length; j++) {
                    if (Integer.parseInt(userInput.trim())-1 == j) {
                        validCat = true;
                        category = categories[j];
                        itemList = switch(categories[j]) {
                            case "sizes" ->     Arrays.stream(DeliData.SIZE_LIST).collect(Collectors.toCollection(ArrayList::new));
                            case "breads" ->    Arrays.stream(DeliData.BREAD_LIST).collect(Collectors.toCollection(ArrayList::new));
                            case "meats" ->     s.getMeats();
                            case "cheeses" ->   s.getCheeses();
                            case "toppings" ->  s.getToppings();
                            case "sauces" ->    s.getSauces();
                            case "extras" ->    s.getExtras();
                            default -> throw new IllegalStateException(DeliData.INVALID_SANDWICH_INPUT);
                        };
                        break;
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println(DeliData.INVALID_MENU_INPUT);
                if (DEBUG) e.printStackTrace();
            }
        } while (!validCat);

        //Turn that list into an array so we can use it in our method
        String[] itemNames = new String[itemList.size()];
        itemNames = itemList.toArray(itemNames);

        //If this is a signature sandwich, note that it was modified
        s.setModified();

        //Modify the selected category
        if (category.equalsIgnoreCase("sizes") || category.equalsIgnoreCase("breads")) {
            //Handle these separately, or else the user would see the menu for these parameters twice
            switch (category) {
                case "sizes" ->     addItemParameter(s, SIZE_SANDWICH_SELECTION, DeliData.INVALID_SIZE_INPUT, DeliData.SIZE_LIST, s::setSize);
                case "breads" ->    addItemParameter(s, BREAD_SELECTION, DeliData.INVALID_BREAD_INPUT, DeliData.BREAD_LIST, s::setBread);
            }
        } else if (itemList.isEmpty()) {
            System.out.println(DeliData.EMPTY_INGREDIENT_PROMPT);
        } else {
            String modifySelection = generatePrompt(itemNames, DeliData.MODIFY_INGREDIENT_PROMPT);
            boolean validMod = false;
            do {
                String userInput = getInput(modifySelection);
                try {
                    for (var j = 0; j < itemNames.length; j++) {
                        if (Integer.parseInt(userInput.trim()) - 1 == j) {
                            validMod = true;
                            switch (category) {
                                case "meats" ->     s.setMeat(itemNames[j], false);
                                case "cheeses" ->   s.setCheese(itemNames[j], false);
                                case "toppings" ->  s.setTopping(itemNames[j], false);
                                case "sauces" ->    s.setSauce(itemNames[j], false);
                                case "extras" ->    s.setExtra(itemNames[j], false);
                                default -> throw new IllegalStateException(DeliData.INVALID_SANDWICH_INPUT);
                            }
                            break;
                        }
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println(DeliData.INVALID_MENU_INPUT);
                    if (DEBUG) e.printStackTrace();
                }
            } while (!validMod);
        }
    }

    /**
     * Simulate checking out the current {@link Order}.
     * As this project is merely a proof-of-concept, no actual transaction behavior is implemented.
     * The user is prompted to either confirm or cancel the order, and if the order is confirmed, a {@link Receipt} is printed using that class's corresponding method.
     * See the {@link Receipt} class for further documentation of that process.
     * User input is repeated until a valid input is received.
     */
    private static void checkout() {
        current.display(false, true);
        if (current.getOrderSize() > 0) {
            boolean valid = false;
            do {
                String userInput = getInput(DeliData.CHECKOUT_MENU);
                try {
                    switch (Integer.parseInt(userInput)) {
                        case 1 -> {
                            Receipt.writeOrder(current);
                            System.out.println(DeliData.OUTPUT_SUCCESS);
                        }
                        case 2 -> current = new Order();
                    }
                    state = MenuState.ORDER;
                    valid = true;
                } catch (IOException e) {
                    System.out.println(DeliData.OUTPUT_FAILED);
                    if (DEBUG) e.printStackTrace();
                } catch (IllegalArgumentException e) {
                    System.out.println(DeliData.INVALID_MENU_INPUT);
                    if (DEBUG) e.printStackTrace();
                }
            } while (!valid);
        } else {
            state = MenuState.ORDER;
        }
    }

    /**
     * Generates a menu prompt given a list of items to display on the menu, and a given prompt for the user.
     * Populating the menus in this manner allows for easy modification of the parameters of the deli,
     * as well as allowing for creating new menus in the system without needing to manually define a menu tree display every single time.
     * @param itemNames The list of items to display.
     *                  These item lists should be stored in {@link DeliData} and referenced through that class as static constants.
     * @param prompt The prompt for the user. This is always displayed first,
*                    and should also be stored in {@link DeliData} and referenced through that class as a static constant.
     */
    private static String generatePrompt(String[] itemNames, String prompt) {
        StringBuilder output = new StringBuilder(prompt + "\n");
        for (var i = 0; i < itemNames.length; i++) {
            String toAppend = ItemFormatter.format(itemNames[i]);
            output.append(i+1).append(" - ").append(toAppend).append("\n");
        }
        return output.toString();
    }

    /**
     * Modifies the parameter of a given {@link Item} through an anonymous method reference.
     * The user is prompted with a list of options as created by the above method {@code generatePrompt},
     * and their input is matched to the correct parameter in the list of names being used from {@link DeliData}.
     * User input is repeated until a valid input is received.
     * @param i The {@link Item} to modify the parameter of.
     *          While this field is unused in the method body, it is required for the method reference used by {@link Consumer} to work correctly.
     * @param prompt The prompt for the user. This is always displayed first,
     *                      and should also be stored in {@link DeliData} and referenced through that class as a static constant.
     * @param itemNames The list of items to display.
     *                  These item lists should be stored in {@link DeliData} and referenced through that class as static constants.
     * @param field The actual parameter to modify in the given {@link Item}, passed as an anonymous method reference.
     *              In this way, this method can be reused to apply parameters to any item, as long as the parameter is a {@link String}.
     *
     */
    private static void addItemParameter(Item i, String prompt, String error, String[] itemNames, Consumer<String> field) {
        boolean valid = false;
        do {
            String userInput = getInput(prompt);
            try {
                for (var j = 0; j < itemNames.length; j++) {
                    if (Integer.parseInt(userInput.trim())-1 == j) {
                        valid = true;
                        field.accept(itemNames[j]);
                        break;
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println(error);
                if (DEBUG) e.printStackTrace();
            }
        } while (!valid);
    }

    /**
     * Modifies the given parameter of a given {@link Sandwich}. This method is specifically for the parameters
     * stored in the ingredient {@link HashMap}s inside {@link Sandwich}, and thus they cannot use {@code addItemParameter} as the destination value is not a {@link String},
     * but a {@link String} and {@link Boolean} tuple.
     * The user is prompted with a list of options as created by the above method {@code generatePrompt},
     * and their input is matched to the correct parameter in the list of names being used from {@link DeliData}.
     * User input is repeated until a valid input is received. The user must input a comma-separated list of arguments.
     * @param s The {@link Sandwich} to modify the parameter of.
     * @param prompt The prompt for the user. This is always displayed first,
     *                      and should also be stored in {@link DeliData} and referenced through that class as a static constant.
     * @param itemType The name of the {@code HashMap} to modify inside the given {@code Sandwich}, passed as a {@code String}. The argument here should always match the type of
     *                 {@code "meats"}, {@code "cheeses"}, {@code "toppings"}, {@code "sauces"}, or {@code "extras"}, or else an {@code IllegalStateException} will be thrown.
     *                 In this way, this method can be reused to apply parameters to any item, as long as the parameter is a {@link String}.
     * @param itemNames The list of items to display.
     *                  These item lists should be stored in {@link DeliData} and referenced through that class as static constants.
     */
    private static void addListOfSandwichItems(Sandwich s, String prompt, String itemType, String[] itemNames) {
        String userInput = getInput(prompt);
        boolean valid = false;
        if (userInput.toLowerCase().contains("skip") || userInput.isBlank()) {
            System.out.println("Skipping " + itemType + " selection.");
            return;
        }

        //Parse user input as required
        do {
            String[] tokens = userInput.split(",");
            try {
                for (String token : tokens) {
                    for (var j = 0; j < itemNames.length; j++) {
                        if (Integer.parseInt(token.trim()) - 1 == j) {
                            valid = true;
                            switch (itemType.toLowerCase()) {
                                case "meat"     -> s.setMeat(itemNames[j], true);
                                case "cheese"   -> s.setCheese(itemNames[j], true);
                                case "topping"  -> s.setTopping(itemNames[j], true);
                                case "sauce"    -> s.setSauce(itemNames[j], true);
                                case "extra"    -> s.setExtra(itemNames[j], true);
                                default         -> throw new IllegalStateException(DeliData.INVALID_SANDWICH_INPUT);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println(DeliData.INVALID_SANDWICH_INPUT);
                userInput = getInput(prompt);
                if (DEBUG) e.printStackTrace();
            }
        } while (!valid);
    }

    /**
     * Prints an exit message to the console and automatically closes the {@link Scanner} object used for user input.
     */
    private static void exit() {
        System.out.println(DeliData.EXIT_MENU);
        SCANNER.close();
    }

    /**
     * Helper method to retrieve input from the {@link Scanner} while displaying a user prompt.
     * @param prompt The prompt to display to the user before they give their input.
     */
    private static String getInput(String prompt) {
        System.out.println(prompt);
        return SCANNER.nextLine().trim();
    }
}
