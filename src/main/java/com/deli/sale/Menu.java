package com.deli.sale;

import com.deli.data.*;
import com.deli.food.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public abstract class Menu  {
    private static MenuState state = MenuState.HOME;
    private static Order current = new Order();

    private static final Scanner s = new Scanner(System.in);
    private static final boolean DEBUG = true;

    //Make these static constants since they're used in 2 methods
    private static final String SIZE_SANDWICH_SELECTION = generatePrompt(DeliData.SIZE_LIST, DeliData.SIZE_SANDWICH_PROMPT);
    private static final String BREAD_SELECTION = generatePrompt(DeliData.BREAD_LIST, DeliData.BREAD_PROMPT);

    private enum MenuState {
        HOME,
        ORDER,
        SANDWICH,
        SIDE,
        DRINK,
        MODIFY,
        CHECKOUT,
    }

    private Menu(){}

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
                            case 3 ->   state = MenuState.SIDE;
                            case 4 ->   state = MenuState.DRINK;
                            case 5 ->   state = MenuState.MODIFY;
                            case 6 ->   state = MenuState.CHECKOUT;
                            case 7 ->   {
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
                case SIDE -> addSide();
                case DRINK -> addDrink();
                case MODIFY -> {
                    current.display(true, true);
                    userInput = getInput(DeliData.MODIFY_MENU);
                    try {
                        command = Integer.parseInt(userInput);
                        if (command == 0) {
                            state = MenuState.ORDER;
                        } else {
                            if (command <= current.getOrderSize()) {
                                modifyItem(current.getItem(command - 1));
                            } else {
                                throw new InputMismatchException(DeliData.INVALID_MENU_INPUT);
                            }
                        }
                    } catch (Exception e) {
                        System.out.println(DeliData.INVALID_MENU_INPUT);
                        if (DEBUG) e.printStackTrace();
                    }
                }
                case CHECKOUT -> checkout();
            }
        } while (!complete);
    }

    private static void addSandwich() {
        //Make new sandwich
        Sandwich newSand = new Sandwich();

        //Create selection prompts
        String meatSelection = generatePrompt(DeliData.MEAT_LIST, DeliData.MEAT_PROMPT);
        String cheeseSelection = generatePrompt(DeliData.CHEESE_LIST, DeliData.CHEESE_PROMPT);
        String toppingSelection = generatePrompt(DeliData.TOPPING_LIST, DeliData.TOPPING_PROMPT);
        String sauceSelection = generatePrompt(DeliData.SAUCE_LIST, DeliData.SAUCE_PROMPT);
        String extraSelection = generatePrompt(DeliData.EXTRA_LIST, DeliData.EXTRAS_PROMPT);

        //Prompt user to build sandwich
        //NAME
        newSand.setName("Sandwich " + (current.getItemCount("sandwich") + 1));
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

    private static void addSide() {
        //Initialize new side
        Side newSide = new Side();

        //Create selection prompts
        String sideSelection = generatePrompt(DeliData.SIDE_LIST, DeliData.SIDE_PROMPT);
        addItemParameter(newSide, sideSelection, DeliData.INVALID_SIDE_INPUT, DeliData.SIDE_LIST, newSide::setName);

        //Set price if necessary
        //This is a switch statement to make it easily extendable
        switch (newSide.getName().toLowerCase()) {
            case "chips"    -> newSide.setPrice(BigDecimal.valueOf(DeliData.CHIPS_PRICE));
            default         -> newSide.setPrice(BigDecimal.ZERO);
        }

        //Add the final side to our order, then send us back to the order menu
        current.addItem(newSide);
        state = MenuState.ORDER;
    }

    private static void addDrink() {
        //Make new drink
        Drink newDrink = new Drink();

        //Create selection prompts
        String sizeSelection = generatePrompt(DeliData.SIZE_LIST, DeliData.SIZE_DRINK_PROMPT);

        //Add parameter
        newDrink.setName("Drink " + (current.getItemCount("drink") + 1));
        addItemParameter(newDrink, sizeSelection, DeliData.INVALID_SIZE_INPUT, DeliData.SIZE_LIST, newDrink::setSize);

        //Add the final drink to our order, then send us back to the order menu
        current.addItem(newDrink);
        state = MenuState.ORDER;
    }

    private static void modifyItem(Item i) {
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

        //Modify the selected category
        if (category.equalsIgnoreCase("sizes") || category.equalsIgnoreCase("breads")) {
            //Handle these separately, or else the user would see the menu for these parameters twice
            switch (category) {
                case "sizes" ->     addItemParameter(s, SIZE_SANDWICH_SELECTION, DeliData.INVALID_SIZE_INPUT, DeliData.SIZE_LIST, s::setSize);
                case "breads" ->    addItemParameter(s, BREAD_SELECTION, DeliData.INVALID_BREAD_INPUT, DeliData.BREAD_LIST, s::setBread);
            }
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

    private static void checkout() {
        current.display(false, true);
        boolean valid = false;
        do {
            String userInput = getInput(DeliData.CHECKOUT_MENU);
            try {
                if (Integer.parseInt(userInput) == 1) {
                    Receipt.writeOrder(current);
                    System.out.println(DeliData.OUTPUT_SUCCESS);
                }
                current = new Order();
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
    }

    private static String generatePrompt(String[] itemNames, String initialPrompt) {
        StringBuilder output = new StringBuilder(initialPrompt + "\n");
        for (var i = 0; i < itemNames.length; i++) {
            String toAppend = ItemFormatter.format(itemNames[i]);
            output.append(i+1).append(" - ").append(toAppend).append("\n");
        }
        return output.toString();
    }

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

    private static void exit() {
        System.out.println(DeliData.EXIT_MENU);
        s.close();
    }

    private static String getInput(String display) {
        System.out.println(display);
        return s.nextLine().trim();
    }
}
