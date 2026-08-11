// Find the Second Largest Number in the Array 

import java.util.Scanner;

public class _04_Second_largest {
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
        int Largest = arr[0];
        int slargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > Largest) {
                slargest = Largest;
                Largest = arr[i];
            } else if (arr[i] < Largest && arr[i] > slargest) {
                slargest = arr[i];
            }
        }
        System.out.print("Second largest element is : " + slargest);
        Sc.close();
    }
}
