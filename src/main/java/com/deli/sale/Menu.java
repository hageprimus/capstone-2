package com.deli.sale;

import com.deli.ItemFormatter;
import com.deli.food.*;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class Menu  {
    private static MenuState state = MenuState.HOME;
    private static Order current = new Order();
    private static final Scanner s = new Scanner(System.in);

    private static final boolean DEBUG = true;

    private static final String MAIN_MENU = "main menu test";
    private static final String ORDER_MENU = "order menu test";
    private static final String EXIT_MENU = "i am devastated to hear this goodbye everybody";

    private static final String[] SIZE_LIST = {"small", "medium", "large"};
    private static final String[] SIDE_LIST = {"chips", "au jus", "salsa"};

    private static final String SIZE_SANDWICH_PROMPT = "how big";
    private static final String BREAD_PROMPT  = "bread";
    private static final String MEAT_PROMPT = "meat";
    private static final String CHEESE_PROMPT = "cheese";
    private static final String TOPPING_PROMPT = "topping";
    private static final String SAUCE_PROMPT  = "sauce";
    private static final String EXTRAS_PROMPT = "extras";

    private static final String SIZE_DRINK_PROMPT = "";
    private static final String NAME_DRINK_PROMPT  = "";

    private static final String SIDE_PROMPT  = "";

    private static final String INVALID_MENU_INPUT = "Invalid menu input!";
    private static final String INVALID_SIZE_INPUT = "Please enter \"Small\", \"Medium\", or \"Large\".";
    private static final String INVALID_BREAD_INPUT = "pick right bread";
    private static final String INVALID_SANDWICH_INPUT = "Please enter ingredient numbers separated with commas!";
    private static final String INVALID_SIDE_INPUT = "that's not chips";
    private static final String CANCEL_ORDER_PROMPT = "ok damn";

    private enum MenuState {
        HOME,
        ORDER,
        SANDWICH,
        SIDE,
        DRINK,
        CHECKOUT,
    }

    public static void run() {
        //Initialize menu variables
        boolean complete = false;
        String userInput;
        int command;

        //Menu state tree
        do {
            switch (state) {
                case HOME -> {
                    userInput = getInputFromConsole(MAIN_MENU);
                    try {
                        command = Integer.parseInt(userInput);
                        switch (command) {
                            case 1 ->   state = MenuState.ORDER;
                            case 0 ->   {
                                complete = true;
                                exit();
                            }
                            default ->  throw new Exception(INVALID_MENU_INPUT);
                        }
                    } catch (Exception e) {
                        System.out.println(INVALID_MENU_INPUT);
                        if (DEBUG) e.printStackTrace();
                    }
                }
                case ORDER -> {
                    userInput = getInputFromConsole(ORDER_MENU);
                    try {
                        command = Integer.parseInt(userInput);
                        switch (command) {
                            case 1 ->   current.display();
                            case 2 ->   state = MenuState.SANDWICH;
                            case 3 ->   state = MenuState.SIDE;
                            case 4 ->   state = MenuState.DRINK;
                            case 5 ->   state = MenuState.CHECKOUT;
                            case 6 ->   {
                                System.out.println(CANCEL_ORDER_PROMPT);
                                current = new Order();
                                state = MenuState.HOME;
                            }
                            case 0 ->   {
                                complete = true;
                                exit();
                            }
                            default ->  throw new Exception(INVALID_MENU_INPUT);
                        }
                    } catch (Exception e) {
                        System.out.println(INVALID_MENU_INPUT);
                        if (DEBUG) e.printStackTrace();
                    }
                }
                case SANDWICH -> addSandwich();
                case SIDE -> addSide();
                case DRINK -> addDrink();
                case CHECKOUT -> checkout();
            }
        } while (!complete);
    }

    private static void addSandwich() {
        //Make new sandwich
        Sandwich newSand = new Sandwich();

        //Get lists of parameters
        List<String> sizes = Arrays.stream(SIZE_LIST).collect(Collectors.toCollection(ArrayList::new));
        List<String> breads = newSand.getItemNames("bread");
        List<String> meats = newSand.getItemNames("meat");
        List<String> cheeses = newSand.getItemNames("cheese");
        List<String> toppings = newSand.getItemNames("topping");
        List<String> sauces = newSand.getItemNames("sauce");
        List<String> extras = newSand.getItemNames("extra");

        //Create selection prompts
        String sizeSelection = generateOrderPrompt(sizes, SIZE_SANDWICH_PROMPT);
        String breadSelection = generateOrderPrompt(breads, BREAD_PROMPT);
        String meatSelection = generateOrderPrompt(meats, MEAT_PROMPT);
        String cheeseSelection = generateOrderPrompt(cheeses, CHEESE_PROMPT);
        String toppingSelection = generateOrderPrompt(toppings, TOPPING_PROMPT);
        String sauceSelection = generateOrderPrompt(sauces, SAUCE_PROMPT);
        String extraSelection = generateOrderPrompt(extras, EXTRAS_PROMPT);

        //Prompt user to build sandwich
        //NAME
        newSand.setName("Sandwich " + (current.getItemCount("sandwich") + 1));
        addItemParameter(newSand, sizeSelection, INVALID_SIZE_INPUT, sizes, newSand::setSize);
        addItemParameter(newSand, breadSelection, INVALID_BREAD_INPUT, breads, newSand::setBread);
        addListOfSandwichItems(newSand, meatSelection, "meat", meats);
        addListOfSandwichItems(newSand, cheeseSelection, "cheese", cheeses);
        addListOfSandwichItems(newSand, toppingSelection, "topping", toppings);
        addListOfSandwichItems(newSand, sauceSelection, "sauce", sauces);
        addListOfSandwichItems(newSand, extraSelection, "extra", extras);

        //Add the final sandwich to our order, then send us back to the order menu
        current.addItem(newSand);
        state = MenuState.ORDER;
    }

    private static void addSide() {
        //Initialize new side
        Side newSide = null;

        //Get lists of parameters
        //TODO: add multiple types of chips?
        List<String> sides = Arrays.stream(SIDE_LIST).collect(Collectors.toCollection(ArrayList::new));

        //Create selection prompts
        String sideSelection = generateOrderPrompt(sides, SIDE_PROMPT);
        boolean valid = false;
        do {
            String userInput = getInputFromConsole(sideSelection);
            try {
                for (var i = 0; i < sides.size(); i++) {
                    if (Integer.parseInt(userInput.trim())-1 == i) {
                        valid = true;
                        switch (sides.get(i)) {
                            case "chips" -> newSide = new Chips("Potato chips");
                            case "au jus" -> newSide = new Sauce("Au jus", BigDecimal.ZERO);
                            case "salsa" -> newSide = new Sauce("Pico de gallo", BigDecimal.ZERO);
                        }
                        break;
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println(INVALID_SIDE_INPUT);
                if (DEBUG) e.printStackTrace();
                userInput = getInputFromConsole(sideSelection);
            }
        } while (!valid);

        //Add the final side to our order, then send us back to the order menu
        current.addItem(newSide);
        state = MenuState.ORDER;
    }

    private static void addDrink() {
        //Make new drink
        Drink newDrink = new Drink();

        //Get lists of parameters
        //TODO: add multiple types of drink (name field)
        List<String> sizes = Arrays.stream(SIZE_LIST).collect(Collectors.toCollection(ArrayList::new));

        //Create selection prompts
        String sizeSelection = generateOrderPrompt(sizes, SIZE_DRINK_PROMPT);

        //Add parameter
        newDrink.setName("Drink " + (current.getItemCount("drink") + 1));
        addItemParameter(newDrink, sizeSelection, INVALID_SIZE_INPUT, sizes, newDrink::setSize);

        //Add the final drink to our order, then send us back to the order menu
        current.addItem(newDrink);
        state = MenuState.ORDER;
    }

    private static void checkout() {

    }

    private static String generateOrderPrompt(List<String> items, String initialPrompt) {
        StringBuilder output = new StringBuilder(initialPrompt + "\n");
        for (var i = 0; i < items.size(); i++) {
            String toAppend = ItemFormatter.format(items.get(i));
            output.append(i+1).append(" - ").append(toAppend).append("\n");
        }
        return output.toString();
    }

    private static void addItemParameter(Item item, String prompt, String error, List<String> items, Consumer<String> field) {
        String userInput = getInputFromConsole(prompt);
        boolean valid = false;
        do {
            try {
                for (var i = 0; i < items.size(); i++) {
                    if (Integer.parseInt(userInput.trim())-1 == i) {
                        valid = true;
                        field.accept(items.get(i));
                        break;
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println(error);
                if (DEBUG) e.printStackTrace();
                userInput = getInputFromConsole(prompt);
            }
        } while (!valid);
    }

    private static void addListOfSandwichItems(Sandwich s, String prompt, String itemType, List<String> items) {
        String userInput = getInputFromConsole(prompt);
        boolean valid = false;
        if (userInput.toLowerCase().contains("skip")) {
            System.out.println("Skipping " + itemType + " selection.");
            return;
        }

        //Parse user input as required
        do {
            String[] tokens = userInput.split(",");
            try {
                for (String token : tokens) {
                    for (var i = 0; i < items.size(); i++) {
                        if (Integer.parseInt(token.trim()) - 1 == i) {
                            valid = true;
                            if (itemType.equalsIgnoreCase("extra"))
                                s.setExtraFlag(items.get(i), true);
                            else
                                s.setItem(itemType, items.get(i), true);
                            break;
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println(INVALID_SANDWICH_INPUT);
                if (DEBUG) e.printStackTrace();
                userInput = getInputFromConsole(prompt);
            }
        } while (!valid);
    }

    private static void exit() {
        System.out.println(EXIT_MENU);
        s.close();
    }

    private static String getInputFromConsole(String display) {
        System.out.println(display);
        return s.nextLine().trim();
    }
}
