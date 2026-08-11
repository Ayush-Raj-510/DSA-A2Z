// arr = 1 2 4 5
// output = 3
// Your code works ONLY IF:
// Numbers are from 1 to n
// Exactly one number is missing
// No duplicates
// Array size = n - 1


import java.util.Scanner;
public class _13_Missing_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size of the Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n - 1];
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = sc.nextInt();
        }
        int sum = n * (n + 1) / 2;
        int sum2 = 0;
        for (int i = 0; i < arr.length; i++) {
            sum2 = sum2 + arr[i];
        }
        int missing_number = sum - sum2;
        System.out.println("Missing number is : " + missing_number);
        sc.close();
    }
}