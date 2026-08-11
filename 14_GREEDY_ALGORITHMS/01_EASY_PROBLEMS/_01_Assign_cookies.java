// Problem Statement: Assign Cookies 
// Tumhe do arrays diye gaye hain:
// greed[i] → ith child ko minimum kitne size ki cookie chahiye satisfy hone ke liye.
// cookies[j] → jth cookie ka size.
// Rules
// Har child ko sirf ek cookie mil sakti hai.
// Har cookie sirf ek child ko di ja sakti hai.
// Child tabhi satisfy hoga jab:
// cookie size ≥ child greed
// Goal
// Tumhe maximum number of children ko satisfy karna hai.
// Matlab jitne zyada bachchon ko cookie dekar satisfy kar sakte ho, utna count return karo.

import java.util.Arrays;
import java.util.Scanner;

public class _01_Assign_cookies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of greed array : ");
        int n = sc.nextInt();
        int greed[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " th index: ");
            greed[i] = sc.nextInt();
        }
        System.out.print("Enter size of cookies size array : ");
        int m = sc.nextInt();
        int cookies[] = new int[m];
        for (int i = 0; i < m; i++) {
            System.out.print("Enter " + i + " th index: ");
            cookies[i] = sc.nextInt();
        }
        Arrays.sort(greed);
        Arrays.sort(cookies);
        int r = 0;
        int l = 0;
        int count = 0;
        while (r < n && l < m) {
            if (greed[r] <= cookies[l]) {
                r = r + 1;
                count++;
            }
            l = l + 1;
        }
        System.out.print("Maxm No. of Child Satisfies : " + count);
        sc.close();
    }
}
