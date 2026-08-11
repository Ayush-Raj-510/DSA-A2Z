// 📌 Problem Statement
// Given an integer array arr of size n,
// find the contiguous subarray (continuous elements) which has the maximum sum,
// and print both:
// The maximum subarray sum
// The elements of that subarray

//  INPUT : [-2, 1, -3, 4, -1, 2, 1, -5, 4]
// OUTPUT :
// Maximum Subarray Sum: 6
// Subarray: 4 -1 2 1


import java.util.Scanner;
public class _04_KadaneSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int start = 0;      // current subarray start
        int end = 0;        // best subarray end
        int tempStart = 0;  // potential start
        for (int i = 0; i < n; i++) {
            currSum += arr[i];
            if (currSum > maxSum) {
                maxSum = currSum;
                start = tempStart;
                end = i;
            }
            if (currSum < 0) {
                currSum = 0;
                tempStart = i + 1;
            }
        }
        System.out.println("Maximum Subarray Sum: " + maxSum);
        System.out.print("Subarray: ");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}
