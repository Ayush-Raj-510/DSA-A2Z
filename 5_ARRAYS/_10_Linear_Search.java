// Linear search in the array

import java.util.Scanner;
public class _10_Linear_Search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter a number that you want to search : ");
        int num = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.print("Number is present");
        } else {
            System.out.print("Number is not present");
        }
        sc.close();
        
        
    }
}
