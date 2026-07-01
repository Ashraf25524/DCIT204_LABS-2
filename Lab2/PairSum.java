package Lab2;

import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Step 1: Get array size
        System.out.print("Enter number of elements: ");
        int size = input.nextInt();

        int[] array = new int[size];

        // Step 2: Input array elements
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            array[i] = input.nextInt();
        }

        // Step 3: Get target sum
        System.out.print("Enter target sum: ");
        int target = input.nextInt();

        boolean found = false;

        // Step 4: Brute force search
        System.out.println("\n===== SEARCH RESULTS =====");

        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {

                if (array[i] + array[j] == target) {

                    System.out.println("Pair Found!");
                    System.out.println("Index " + i + " (Value: " + array[i] + ")");
                    System.out.println("Index " + j + " (Value: " + array[j] + ")");
                    System.out.println(array[i] + " + " + array[j] + " = " + target);
                    System.out.println("------------------------");

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No pair found that adds up to " + target);
        }

        input.close();
    }
}