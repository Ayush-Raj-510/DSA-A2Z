// Implement pow(x, n), which calculates x raised to the power n (i.e., xn).
// Example 1:
// Input: x = 2.00000, n = 10
// Output: 1024.00000


// RECURSION LOGIC

// class Solution {
//     public double myPow(double x, int n) {
//         if (n == 0) {
//             return 1;
//         }
//         if (n < 0) {
//             return 1 / myPow(x, -n);
//         }
//         return x * myPow(x, n - 1);
//     }
// }

// But it will fail in leetcode qno. 50 because :
// 1. Recursion depth can become very large.
// 2. It can cause Stack Overflow.
// 3. -n overflows for Integer.MIN_VALUE.
// 4. Time complexity: (O(|n|)).




// Accepted and corrected Logic : 

import java.util.Scanner;
public class _01_Pow_x_n {
    public static double pow(double x, int n) {
        long power = n;
        if (power < 0) {
            x = 1 / x;
            power = -power;
        }
        double result = 1;
        while (power > 0) {
            if (power % 2 == 1) {
                result = result * x;
                power--;
            } else {
                x = x * x;
                power = power / 2;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of x: ");
        double x = sc.nextDouble();
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        System.out.println("Pow(" + x + "," + n + ") : " + pow(x, n));
        sc.close();
    }
}

