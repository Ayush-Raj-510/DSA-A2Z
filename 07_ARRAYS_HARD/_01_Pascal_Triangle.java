import java.util.Scanner;

public class _01_Pascal_Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        // Generate Pascal Triangle
        for (int i = 0; i < n; i++) {
            arr[i][0] = 1;   // first element of every row is 1

            for (int j = 1; j <= i; j++) {
                arr[i][j] = arr[i - 1][j - 1] + arr[i - 1][j];
            }
        }
        // Print Pascal Triangle
        System.out.println("\nPascal Triangle:");
        for (int i = 0; i < n; i++) {
            // spaces for triangle shape
            for (int sp = 1; sp <= n - i; sp++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
