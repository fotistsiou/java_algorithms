package fotistsiou.java.algorithms.classics.integerbounds;

import java.util.Scanner;

/**
 * Calculating Min & Max Integer
 * -----------------------------
 * 1. Write the formula for calculating the upper (max) possible value of an int variable.
 * 2. Write the formula for calculating the lower (min) possible value of an int variable.
 */

public class IntegerBounds {

    // Typically, integers are stored as 4 bytes (32 bits).
    private static final int INTEGER_BITS = 32;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter an integer: ");
        String input = scanner.nextLine();

        System.out.println(describe(input));
    }

    public static int maxInt() {
        // Maximum signed int value: 2^(31) - 1 = +2147483647
        return (int) (Math.pow(2, (INTEGER_BITS - 1)) - 1); // Removed Math.round (it's redundant here)
    }

    public static int minInt() {
        // Minimum signed int value: -(2^31) = -2147483648
        return (int) -Math.pow(2, (INTEGER_BITS - 1));
    }

    public static String describe(String input) {
        try {
            // Parse the input string to an integer
            int inputInt = Integer.parseInt(input);

            int maxInt = maxInt();
            int minInt = minInt();

            // Check the input against bounds
            if (inputInt == maxInt) {
                return "Max Integer: " + inputInt;
            } else if (inputInt == minInt) {
                return "Min Integer: " + inputInt;
            } else {
                return "Integer between INT_MIN (" + minInt + ") and INT_MAX (" + maxInt + "): " + inputInt;
            }
        } catch (NumberFormatException e) {
            // Handle invalid input
            return "Out of bounds integer value.";
        }
    }
}
