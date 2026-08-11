// 📌 Problem Statement (PS)
// Given an integer array of even size, rearrange the elements of the array such that positive and negative numbers appear alternately,
// starting with a positive number.
// Input: arr = [3, -2, -1, 5, 4, -7]
// Output: [3, -2, 5, -1, 4, -7]
// Your code is 100% correct if ALL these conditions are true:
// Array length even hai
// Positive numbers = Negative numbers
// 0 array mein nahi hai (ya aap 0 ko negative treat karna chahte ho)



import java.util.Scanner;
public class _05_Rearrange_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array in even number : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int ans[] = new int[n];
        int pos = 0; // positive numbers ke liye even index
        int neg = 1; // negative numbers ke liye odd index
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                ans[pos] = arr[i];
                pos = pos + 2;
            } else {
                ans[neg] = arr[i];
                neg = neg + 2;
            }
        }
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
        sc.close();
    }
}
