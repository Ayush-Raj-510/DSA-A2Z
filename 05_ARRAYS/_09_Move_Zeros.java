// MOVE ZEROS TO THE END OF THE ARRAY 
// arr=[0,3,5,4,0,6]
// arr=[3,5,4,6,0,0]

import java.util.Scanner;
public class _09_Move_Zeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = sc.nextInt();
        }
        int index = 0; // position for next non-zero
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }
        // fill remaining positions with 0
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }
        System.out.println("After moving the zeros: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();

    }
}
