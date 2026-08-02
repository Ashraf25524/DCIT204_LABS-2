import java.util.Scanner;

public class FindMax {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();

        int[] numbers = new int[size];

        System.out.println("\nEnter the array elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        int maximum = numbers[0];
        int maximumIndex = 0;

        for (int i = 1; i < size; i++) {

            if (numbers[i] > maximum) {
                maximum = numbers[i];
                maximumIndex = i;
            }

        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Maximum Value : " + maximum);
        System.out.println("Index         : " + maximumIndex);

        input.close();
    }
}