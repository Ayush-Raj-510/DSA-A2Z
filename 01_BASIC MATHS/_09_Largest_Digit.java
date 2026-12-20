// Find the largest digit in a number
// Input: n = 58241
// Output: 8
// Explanation: The digits are 5, 8, 2, 4, 1, and the largest among them is 8.

import java.util.Scanner;

public class _09_Largest_Digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number ");
        int n = sc.nextInt();
        int largestdigit = 0;
        while (n > 0) {
            int lastdigit = n % 10;
            if (lastdigit > largestdigit) {
                largestdigit = lastdigit;
            }
            n = n / 10;
        }
        System.out.print("Largest Digit : "+largestdigit);
        sc.close();
    }
}
