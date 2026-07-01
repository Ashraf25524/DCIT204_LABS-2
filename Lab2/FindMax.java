package Lab2;

import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Step 1: Get array size
        System.out.print("Enter number of elements: ");
        int size = input.nextInt();

        int[] array = new int[size];

        // Step 2: Fill array with user input
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            array[i] = input.nextInt();
        }

        // Step 3: Assume first element is max
        int max = array[0];
        int maxIndex = 0;

        // Step 4: Find max value and index
        for (int i = 1; i < size; i++) {
            if (array[i] > max) {
                max = array[i];
                maxIndex = i;
            }
        }

        // Step 5: Output result
        System.out.println("\n===== RESULT =====");
        System.out.println("Maximum Value: " + max);
        System.out.println("Index of Maximum Value: " + maxIndex);

        input.close();
    }
}