import java.util.Scanner;

/**
 * FindMax.java
 *
 * Interactive program that finds the maximum value in an array
 * and the index at which it occurs, using a linear search.
 *
 * Time Complexity: O(n) - every element is visited exactly once.
 * Space Complexity: O(n) - for storing the input array.
 */
public class FindMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the array from the user
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // Basic validation to avoid a meaningless empty array
        while (size <= 0) {
            System.out.print("Array size must be greater than 0. Please enter again: ");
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

        // Step 4: Linear search for the maximum value and its index
        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        // Step 5: Display the results in a clear, professional format
        System.out.println("\n----- Array Contents -----");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + " : " + numbers[i]);
        }

        System.out.println("\n----- Result -----");
        System.out.println("Maximum Value : " + maxValue);
        System.out.println("Found at Index: " + maxIndex);

        scanner.close();
    }
}
