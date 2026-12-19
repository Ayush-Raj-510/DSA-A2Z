// Problem Statement (PS)
// Given an integer n, count the number of odd digits present in the number and return the count.

import java.util.Scanner;
public class _06_Count_odd_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        int countOdd = 0;
        while (n > 0) {
            int digit = n % 10;
            if (digit % 2 != 0) {
                countOdd++;
            }
            n = n / 10;
        }
        System.out.print("odd digits : " + countOdd);
        sc.close();
    }
}
