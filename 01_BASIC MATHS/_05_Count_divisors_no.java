// Count Divisors
// Example 
// Input: n = 12
// Output: 6
// Explanation: The positive divisors of 12 are 1, 2, 3, 4, 6, and 12. So, the total count is 6.


import java.util.Scanner;
public class _05_Count_divisors_no {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = Sc.nextInt();
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                count++;
            }
        }
        System.out.print("Positive divisors of " + n + " are " + count);
        Sc.close();
    }
}
