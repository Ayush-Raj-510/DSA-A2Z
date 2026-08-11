// 📌 Problem Statement 
// Tumhe ek integer array nums diya gaya hai aur ek integer k diya gaya hai.
// Tumhara task hai yeh count karna ki array ke kitne continuous subarrays ka sum exactly k ke barabar hai.

// ⏱ Complexity (Important for exams/interviews)
// Time Complexity: O(n²)
// Space Complexity: O(1)
// 👉 Ye brute force solution hai
// 👉 Logic samajhne ke liye best
// 👉 Large input ke liye prefix sum + HashMap better hota hai

import java.util.Scanner;
public class _10_SubarraySumEqualsK {
    public static int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum = sum + nums[j];
                if (sum == k) {
                    count++;
                }
            }
            
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        System.out.print("Enter value of k: ");
        int k = sc.nextInt();
        int result = subarraySum(nums, k);
        System.out.println("Total subarrays with sum = " + k + " is : " + result);
        sc.close();
    }
}
