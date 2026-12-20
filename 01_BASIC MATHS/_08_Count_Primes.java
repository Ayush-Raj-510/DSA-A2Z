// Problem kya keh raha hai?
// Tumhe ek number n diya hai. Tumhe count karna hai ki n se chhote kitne prime numbers hain.
// Example:
// n = 10
// 10 se chhote numbers: 2, 3, 4, 5, 6, 7, 8, 9
// Prime numbers hain: 2, 3, 5, 7
// So, answer = 4.
// Important: Prime number woh hota hai jo sirf 1 aur khud se divide hota hai.

// Approach – Sieve of Eratosthenes


import java.util.Scanner;
public class _08_Count_Primes {
    public static int countprimes(int n) {
        boolean prime[] = new boolean[n];
        for (int i = 2; i < n; i++) {
            prime[i] = true;
        }
        for (int i = 2; i * i < n; i++) {
            if (prime[i]) {
                for (int j = i * i; j < n; j = j + i) {
                    prime[j] = false;
                }
            }
        }
        int count = 0;
        for (int i = 2; i < n; i++) {
            if (prime[i]) {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number : ");
        int n = sc.nextInt();
        System.out.print("Prime Numbers between 1 to " + n + " : " + countprimes(n));
        sc.close();
    }
}
