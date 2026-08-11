// WAP to check whether a array is sorted or not 

import java.util.Scanner;

public class _05_Sorted_Array {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter Size of Array : ");
        int n = Sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter Elements of the Array : ");
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = Sc.nextInt();
        }
        boolean sorted = true;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                sorted = false;
                break;
            }
        }

        if (sorted) {
            System.out.print("Array is sorted");
        } 
        else {
            System.out.print("Array is not sorted");
        }

        Sc.close();
    }
}
