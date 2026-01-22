import java.util.Scanner;

public class ArrayDataAnalysis {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ---------------- SINGLE DIMENSIONAL ARRAY ----------------
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Calculations
        int sum = 0;
        int max = arr[0];
        int min = arr[0];

        for (int i = 0; i < n; i++) {
            sum += arr[i];

            if (arr[i] > max)
                max = arr[i];

            if (arr[i] < min)
                min = arr[i];
        }

        double average = (double) sum / n;

        // ---------------- MANUAL SORTING (ASCENDING) ----------------
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        // ---------------- OUTPUT ----------------
        System.out.println("\n----- Data Analysis Result -----");
        System.out.println("Sum     : " + sum);
        System.out.println("Average : " + average);
        System.out.println("Maximum : " + max);
        System.out.println("Minimum : " + min);

        System.out.print("Sorted Array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        // ---------------- MULTI-DIMENSIONAL ARRAY ----------------
        System.out.println("\n\n----- 2D Array Example -----");

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };

        System.out.println("2D Array Elements:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // ---------------- EXCEPTION HANDLING ----------------
        try {
            System.out.println("\nAccessing invalid index:");
            System.out.println(arr[n]); // This will cause exception
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception Caught: Array index out of bounds!");
        }

        sc.close();
    }
}
