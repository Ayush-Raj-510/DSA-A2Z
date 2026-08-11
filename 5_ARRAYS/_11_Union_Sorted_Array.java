// Union of two sorted arrays without duplicates
// Works only if arrays are sorted
// arr1 = [1, 2, 4, 5, 6]
// arr2 = [2, 3, 5, 7]
// Output = 1 2 3 4 5 6 7

import java.util.Scanner;
public class _11_Union_Sorted_Array {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // Input first array
        System.out.print("Enter size of first array: ");
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

        // Input second array
        System.out.print("Enter size of second array: ");
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        int i = 0, j = 0;
        int last = Integer.MIN_VALUE;

        System.out.print("Union: ");

        // Main union logic
        while (i < n1 && j < n2) {
            int val;

            if (arr1[i] < arr2[j]) {
                val = arr1[i];
                i++;
            } 
            else if (arr1[i] > arr2[j]) {
                val = arr2[j];
                j++;
            } 
            else { // both equal
                val = arr1[i];
                i++;
                j++;
            }

            if (val != last) {
                System.out.print(val + " ");
                last = val;
            }
        }

        // Remaining elements of first array
        while (i < n1) {
            if (arr1[i] != last) {
                System.out.print(arr1[i] + " ");
                last = arr1[i];
            }
            i++;
        }

        // Remaining elements of second array
        while (j < n2) {
            if (arr2[j] != last) {
                System.out.print(arr2[j] + " ");
                last = arr2[j];
            }
            j++;
        }

        sc.close();
    }
}
