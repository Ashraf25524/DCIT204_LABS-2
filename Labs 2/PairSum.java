import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the array size from the user
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        while (size <= 1) {
            System.out.print("Array size must be at least 2 to form a pair. Please enter again: ");
            size = scanner.nextInt();
        }

        // Step 2: Create the array and collect elements from the user
        int[] numbers = new int[size];
        System.out.println("\nEnter " + size + " integer value(s):");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // Step 3: Get the target sum from the user
        System.out.print("\nEnter the Target Sum: ");
        int target = scanner.nextInt();

        // Step 4: Brute Force (Nested Loop) search for a matching pair
        boolean pairFound = false;
        int firstIndex = -1;
        int secondIndex = -1;

        outerLoop:
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    pairFound = true;
                    break outerLoop;
                }
            }
        }

        // Step 5: Display the results in a clear, professional format
        System.out.println("\n===================================");
        System.out.println("           RESULTS SUMMARY          ");
        System.out.println("===================================");
        System.out.println("Target Sum          : " + target);

        if (pairFound) {
            int firstValue = numbers[firstIndex];
            int secondValue = numbers[secondIndex];

            System.out.println("Pair Found          : Yes");
            System.out.println("Indices             : [" + firstIndex + ", " + secondIndex + "]");
            System.out.println("Values              : " + firstValue + " and " + secondValue);
            System.out.println("Equation            : " + firstValue + " + " + secondValue + " = " + target);
        } else {
            System.out.println("Pair Found          : No");
            System.out.println("No pair of numbers in the array sums to " + target + ".");
        }

        System.out.println("===================================");

        scanner.close();
    }
}
