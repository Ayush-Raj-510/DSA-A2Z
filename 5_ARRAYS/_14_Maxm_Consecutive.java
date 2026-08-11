// MAXIMUM CONSECUTIVE ONES
// INPUT : 1 1 0 1 1 1 0 1 1
// OUTPUT : 3

import java.util.Scanner;
public class _14_Maxm_Consecutive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = sc.nextInt();
        }
        int count = 0;
        int maxm = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                count++;                 // consecutive 1 mila
                if (count > maxm) {
                    maxm = count;        // maximum update
                }
            } else {
                count = 0;               // 0 mila → streak break
            }
        }
        System.out.println("Maximum consecutive ones : " + maxm);
        sc.close();
    }
}
