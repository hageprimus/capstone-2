package com.deli.sale;

import com.deli.ItemFormatter;
import com.deli.food.*;
import java.util.*;

public class Menu {
    private static MenuState state = MenuState.HOME;
    private static Order current = new Order();
    private static final Scanner s = new Scanner(System.in);

    private static final boolean DEBUG = true;

    private static final String MAIN_MENU = "main menu test";
    private static final String ORDER_MENU = "order menu test";
    private static final String EXIT_MENU = "i am devastated to hear this goodbye everybody";

    private static final String SIZE_SANDWICH_PROMPT = "how big";
    private static final String BREAD_PROMPT  = "bread";
    private static final String MEAT_PROMPT = "meat";
    private static final String CHEESE_PROMPT = "cheese";
    private static final String TOPPING_PROMPT = "topping";
    private static final String SAUCE_PROMPT  = "sauce";
    private static final String DRINK_PROMPT  = "";
    private static final String SIDE_PROMPT  = "";

    private static final String INVALID_MENU_INPUT = "Invalid menu input!";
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

        //Create selection lists
        List<String> breads = newSand.getItemNames("bread");
        List<String> meats = newSand.getItemNames("meat");
        List<String> cheeses = newSand.getItemNames("cheese");
        List<String> toppings = newSand.getItemNames("topping");
        List<String> sauces = newSand.getItemNames("sauce");

        //Create selection prompts
        String breadSelection = generateOrderPrompt(breads, BREAD_PROMPT);
        String meatSelection = generateOrderPrompt(meats, MEAT_PROMPT);
        String cheeseSelection = generateOrderPrompt(cheeses, CHEESE_PROMPT);
        String toppingSelection = generateOrderPrompt(toppings, TOPPING_PROMPT);
        String sauceSelection = generateOrderPrompt(sauces, SAUCE_PROMPT);

        //Prompt user to build sandwich
        //SIZE (name sandwich by size)


        //BREAD
        String userInput;
        do {
            userInput = getInputFromConsole(breadSelection);
            try {
                for (var i = 0; i < breads.size(); i++) {
                    if (Integer.parseInt(userInput.trim()) == i) {
                        newSand.setBread(breads.get(i));
                        break;
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println(INVALID_SANDWICH_INPUT);
                if (DEBUG) e.printStackTrace();
            }
        } while (newSand.getBread().isEmpty());

        //OTHER ITEMS
        addSandwichItem(meatSelection, "meat", meats, newSand);
        addSandwichItem(cheeseSelection, "cheese", cheeses, newSand);
        addSandwichItem(toppingSelection, "topping", toppings, newSand);
        addSandwichItem(sauceSelection, "sauce", sauces, newSand);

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

    private static void addSandwichItem(String prompt, String itemType, List<String> items, Sandwich s) {
        String userInput = getInputFromConsole(prompt);
        if (userInput.toLowerCase().contains("skip")) {
            System.out.println("Skipping " + itemType + " selection.");
            return;
        }

        //Parse user input as required
        String[] tokens = userInput.split(",");
        try {
            for (String token : tokens) {
                for (var i = 0; i < items.size(); i++) {
                    if (Integer.parseInt(token.trim()) == i+1) {
                        s.setItem(itemType, items.get(i), true);
                        break;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(INVALID_SANDWICH_INPUT);
            if (DEBUG) e.printStackTrace();
        }
    }

    private static void exit() {
        System.out.println(EXIT_MENU);
        closeScanner();
    }

    private static String getInputFromConsole(String display) {
        System.out.println(display);
        return s.nextLine().trim();
    }

    private static void closeScanner() {
        s.close();
    }
}
