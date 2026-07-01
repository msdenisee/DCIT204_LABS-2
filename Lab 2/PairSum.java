import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " integer values:");
        for (int i = 0; i < n; i++) {
            System.out.print("  Element [" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        System.out.print("Enter the target sum: ");
        int target = scanner.nextInt();

        boolean found = false;

        // Brute force: check every pair (i, j) with i < j
        outerLoop: for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("\n==================================");
                    System.out.println("         PAIR FOUND");
                    System.out.println("==================================");
                    System.out.println("Index 1: " + i + "  -> Value: " + arr[i]);
                    System.out.println("Index 2: " + j + "  -> Value: " + arr[j]);
                    System.out.println("Equation: " + arr[i] + " + " + arr[j] + " = " + target);
                    System.out.println("==================================");
                    found = true;
                    break outerLoop;
                }
            }
        }

        if (!found) {
            System.out.println("\nNo pair was found that sums to " + target + ".");
        }

        scanner.close();
    }
}
