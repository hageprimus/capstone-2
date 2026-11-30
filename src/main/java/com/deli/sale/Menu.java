package com.deli.sale;

import java.util.Scanner;

public class Menu {
    private static Order current;
    private static final Scanner s = new Scanner(System.in);

    private static final boolean DEBUG = true;

    private static final String MAIN_MENU = "";
    private static final String ORDER_MENU = "";
    private static final String EXIT_MENU = "";

    private static final String INVALID_MENU_INPUT = "Invalid menu input!";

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
        String userInput = "";
        int command = 0;
        MenuState state = MenuState.HOME;

        //Menu state tree
        do {
            switch (state) {
                case HOME -> {
                    userInput = getInputFromConsole(MAIN_MENU, s);
                    try {
                        command = Integer.parseInt(userInput);
                        switch (command) {
                            case 1 ->   state = MenuState.ORDER;
                            case 0 ->   exit();
                            default ->  throw new Exception(INVALID_MENU_INPUT);
                        }
                    } catch (Exception e) {
                        System.out.println(INVALID_MENU_INPUT);
                        if (DEBUG) e.printStackTrace();
                    }
                }
                case ORDER -> {
                    userInput = getInputFromConsole(ORDER_MENU, s);
                    try {
                        command = Integer.parseInt(userInput);
                        switch (command) {
                            case 1 ->   current.display();
                            case 2 ->   state = MenuState.SANDWICH;
                            case 3 ->   state = MenuState.SIDE;
                            case 4 ->   state = MenuState.DRINK;
                            case 5 ->   state = MenuState.CHECKOUT;
                            case 6 ->   state = MenuState.HOME;
                            case 0 ->   exit();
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
    }

    private static void addSide() {

    }

    private static void addDrink() {

    }
    private static void checkout() {
    }

    private static void exit() {
        System.out.println(EXIT_MENU);
        closeScanner(s);
    }

    private static String getInputFromConsole(String display, Scanner s) {
        System.out.println(display);
        return s.nextLine().trim();
    }

    private static void closeScanner(Scanner s) {
        s.close();
    }
}
