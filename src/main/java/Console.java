

import java.math.BigDecimal;
import java.util.Scanner;

public class Console {
    static final Scanner scanner;

    public Console() {
    }

    public static String promptForString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public static int promptForInt(String prompt) {
        System.out.print(prompt);
        int result = scanner.nextInt();
        scanner.nextLine();
        return result;
    }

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

    static {
        scanner = new Scanner(System.in);
    }
}
