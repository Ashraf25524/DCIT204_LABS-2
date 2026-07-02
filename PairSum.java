import java.util.Scanner;

/**
 * PairSum.java
 *
 * Interactive program that searches for a unique pair of numbers
 * in an array whose sum equals a user-supplied target value.
 *
 * Approach: Brute Force (Nested Loop) Search.
 * Time Complexity: O(n^2) - a nested loop compares every pair of elements.
 * Space Complexity: O(n) - for storing the input array.
 */
public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array from the user
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        while (size <= 1) {
            System.out.print("Array size must be at least 2 to form a pair. Please enter again: ");
            size = scanner.nextInt();
        }

        // Step 2: Create the array
        int[] numbers = new int[size];

        // Step 3: Collect each element from the user
        System.out.println("Enter " + size + " integer values:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 4: Get the target sum
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 5: Brute force (nested loop) search for a matching pair
        boolean found = false;

        for (int i = 0; i < numbers.length && !found; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("\n----- Result -----");
                    System.out.println("Pair Found!");
                    System.out.println("Index " + i + " : " + numbers[i]);
                    System.out.println("Index " + j + " : " + numbers[j]);
                    System.out.println("Equation   : " + numbers[i] + " + " + numbers[j] + " = " + target);
                    found = true;
                    break;
                }
            }
        }

        // Step 6: Handle the case where no pair sums to the target
        if (!found) {
            System.out.println("\n----- Result -----");
            System.out.println("No pair of elements in the array sums to " + target + ".");
        }

        scanner.close();
    }
}
