// FIND THE NUMBER THAT APPEARS ONCE AND THE OTHER NUMBERS APPEARS TWICE 
// INPUT : 1 1 2 2 3 5 5 4 4
// OUTPUT : 3

import java.util.Scanner;
public class _15_Find_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = sc.nextInt();
        }
        int xor = 0;
        for (int i = 0; i < arr.length; i++) {
            xor = xor ^ arr[i];
        }
        System.out.print("number is : " + xor);
        sc.close();
    }
}
