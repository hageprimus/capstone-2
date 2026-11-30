package com.deli.sale;

import com.deli.ItemFormatter;
import com.deli.food.*;
import java.util.*;
import java.util.stream.Collectors;

public class Menu {
    private static MenuState state = MenuState.HOME;
    private static Order current = new Order();
    private static final Scanner s = new Scanner(System.in);

    private static final boolean DEBUG = true;

    private static final String MAIN_MENU = "main menu test";
    private static final String ORDER_MENU = "order menu test";
    private static final String EXIT_MENU = "i am devastated to hear this goodbye everybody";

    private static final String[] SIZE_LIST = {"small", "medium", "large"};
    private static final String SIZE_SANDWICH_PROMPT = "how big";
    private static final String BREAD_PROMPT  = "bread";
    private static final String MEAT_PROMPT = "meat";
    private static final String CHEESE_PROMPT = "cheese";
    private static final String TOPPING_PROMPT = "topping";
    private static final String SAUCE_PROMPT  = "sauce";
    private static final String EXTRAS_PROMPT = "extras";
    private static final String DRINK_PROMPT  = "";
    private static final String SIDE_PROMPT  = "";

    private static final String INVALID_MENU_INPUT = "Invalid menu input!";
    private static final String INVALID_SIZE_INPUT = "Please enter \"Small\", \"Medium\", or \"Large\".";
    private static final String INVALID_BREAD_INPUT = "pick right bread";
    private static final String INVALID_SANDWICH_INPUT = "Please enter ingredient numbers separated with commas!";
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

        //Create selection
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
        newSand.setName("Sandwich" + current.getItemCount("sandwich") + 1);
        addSingleSandwichItem(sizeSelection, "size", sizes, newSand, INVALID_SIZE_INPUT);
        addSingleSandwichItem(breadSelection, "bread", breads, newSand, INVALID_BREAD_INPUT);
        addListOfSandwichItems(meatSelection, "meat", meats, newSand);
        addListOfSandwichItems(cheeseSelection, "cheese", cheeses, newSand);
        addListOfSandwichItems(toppingSelection, "topping", toppings, newSand);
        addListOfSandwichItems(sauceSelection, "sauce", sauces, newSand);
        addListOfSandwichItems(extraSelection, "extra", extras, newSand);

        //Add the final sandwich to our order, then send us back to the order menu
        current.addItem(newSand);
        state = MenuState.ORDER;
    }

    private static void addSide() {
    }

    private static void addDrink() {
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

    private static void addSingleSandwichItem(String prompt, String itemType, List<String> items, Sandwich s, String error) {
        String userInput = getInputFromConsole(prompt);
        boolean valid = false;
        do {
            try {
                for (var i = 0; i < items.size(); i++) {
                    if (Integer.parseInt(userInput.trim())-1 == i) {
                        valid = true;
                        //TODO: make this less brittle possibly?
                        if (itemType.equalsIgnoreCase("size"))
                            s.setSize(items.get(i));
                        else
                            s.setBread(items.get(i));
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

    private static void addListOfSandwichItems(String prompt, String itemType, List<String> items, Sandwich s) {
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
