// ROTATE AN ARRAY BY K PLACES 
// arr=[1,2,3,4,5,6] k=3 
// arr=[4,5,6,1,2,3]

import java.util.Scanner;
public class _08_Rotate_Array {
    static void reverse(int arr[], int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    static void rotate(int[] arr, int k, boolean right) {
        int n = arr.length;
        k = k % n;

        if (right) {
            reverse(arr, 0, n - 1);
            reverse(arr, 0, k - 1);
            reverse(arr, k, n - 1);
        } else {
            reverse(arr, 0, k - 1);
            reverse(arr, k, n - 1);
            reverse(arr, 0, n - 1);
        }
    }

    static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter k (rotation count): ");
        int k = sc.nextInt();

        int[] rightArr = arr.clone();
        int[] leftArr = arr.clone();

        rotate(rightArr, k, true);   // right rotation
        rotate(leftArr, k, false);  // left rotation

        System.out.print("Right Rotate: ");
        printArray(rightArr);

        System.out.print("Left Rotate: ");
        printArray(leftArr);

        sc.close();
    }
}
