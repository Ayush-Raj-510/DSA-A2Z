// LCM of Two Numbers
// Example 
// Input: n1 = 14, n2 = 8
// Output: 56
// Explanation: 56 is the smallest positive number divisible by both 14 and 8.


import java.util.Scanner;

public class _11_LCM {
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public static int lcm(int n1, int n2) {
        int ans = (n1 * n2) / gcd(n1, n2);
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number 1 : ");
        int num1 = sc.nextInt();
        System.out.print("Enter Number 2 : ");
        int num2 = sc.nextInt();
        System.out.print("LCM of " + num1 + " " + num2 + " is : " + lcm(num1, num2));
        sc.close();
    }
}
