package com.pluralsight;

import java.math.BigDecimal;
import java.util.Scanner;

public class Console {
    static final Scanner scanner;

    public Console() {
    }

    public static String promptForString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

//    public static int promptForInt(String prompt) {
//        System.out.print(prompt);
//        int result = scanner.nextInt();
//        scanner.nextLine();
//        return result;
//    }
    public static double promptForDouble(String prompt) {
        System.out.print(prompt);
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    public static BigDecimal promptForBigDecimal(String prompt) {
        System.out.print(prompt);
        BigDecimal value = scanner.nextBigDecimal();
        scanner.nextLine();
        return value;
    }

    public static boolean promptForBoolean(String prompt){
        while (true) {
            String input = promptForString(prompt + "(y/n): ").toLowerCase();
            if (input.equals("y") || input.equals("yes")){
                return true;
            }
            if (input.equals("n") || input.equals("no")) {
                return false;
            }
            System.out.println("Please enter y or n.");
        }
    }
    //Throws exception handling to catch any errors with input.
    public static int promptForInt(String prompt){
        while (true) {
            String input = promptForString(prompt);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println( "Please Enter a whole number.");
            }
        }
    }
    static {
        scanner = new Scanner(System.in);
    }
}
