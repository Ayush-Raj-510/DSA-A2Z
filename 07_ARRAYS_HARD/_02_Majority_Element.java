// 📌 Problem Statement (PS) — Majority Element (n/3)
// Problem:
// Given an integer array of size n, find all elements that appear more than ⌊n/3⌋ times in the array.


import java.util.Scanner;
public class _02_Majority_Element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size of Array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter Elements of the Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        // 🔹 Extended Moore's Voting Algorithm (n/3)
        int count1 = 0, count2 = 0;
        int element1 = 0, element2 = 0;
        // Step 1: Find potential candidates
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == element1) {
                count1++;
            } 
            else if (arr[i] == element2) {
                count2++;
            } 
            else if (count1 == 0) {
                element1 = arr[i];
                count1 = 1;
            } 
            else if (count2 == 0) {
                element2 = arr[i];
                count2 = 1;
            } 
            else {
                count1--;
                count2--;
            }
        }
        // Step 2: Verification
        count1 = 0;
        count2 = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == element1) count1++;
            else if (arr[i] == element2) count2++;
        }
        boolean found = false;
        if (count1 > n / 3) {
            System.out.println("Majority Element: " + element1);
            found = true;
        }
        if (count2 > n / 3) {
            System.out.println("Majority Element: " + element2);
            found = true;
        }
        if (!found) {
            System.out.println("No Majority Element (> n/3)");
        }
        sc.close();
    }
}
