// A Perfect Number is a number whose sum of all its proper divisors (excluding the number itself) is equal to the number.
// Explanation: Proper divisors of 6 are 1, 2, 3.
// Sum = 1 + 2 + 3 = 6.

import java.util.Scanner;
public class _07_Perfect_Number {
    public static boolean isperfect(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum = sum + i;
            }
        }
        return sum == n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        if (isperfect(n)) {
            System.out.print("Perfect Number");
        } else {
            System.out.print("Not a Perfect Number");
        }
        sc.close();
    }
}
