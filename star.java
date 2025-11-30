import java.util.Scanner;
public class star {
    public static void main(String[] args) {
        // Array of first 20 numbers
        int[] numbers = {
            1, 2, 3, 4, 5, 6,
            7, 8, 9, 10, 11,
            12, 13, 14, 15,
            16, 17, 18,
            19, 20
        };

        // Define how many numbers per row (must sum to 20)
        int[] rowSizes = {4, 3, 2, 1};

        int index = 0;
        int rows = rowSizes.length;

        for (int i = 0; i < rows; i++) {
            // Print leading spaces for triangle shape
            for (int space = 0; space < i; space++) {
                System.out.print("  ");
            }

            // Print numbers with * in between
            for (int j = 0; j < rowSizes[i]; j++) {
                System.out.printf("%2d", numbers[index++]);
                if (j < rowSizes[i] - 1) {
                    System.out.print(" * ");
                }
            }

            System.out.println(); // Move to next line
        }
    }
}
