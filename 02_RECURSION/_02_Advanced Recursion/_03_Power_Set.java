// Problem Statement

// Given an integer array nums containing unique elements, return the power set of the array. The power set means the collection
// of all possible subsets.
// A subset is a collection formed by choosing zero or more elements from an array, while keeping the relative order of the
// chosen elements.
// For example, for: nums = [1, 2, 3] [1, 3] is a subset and [3, 1] is not a subset.
// The order of the subsets in the result does not matter.

// Example 1
// Input: nums = [1, 2, 3]
// Output: [[], [1], [1, 2], [1, 2, 3], [1, 3], [2], [2, 3], [3]]
// Explanation: All possible selections from the array form the power set.




import java.util.*;
public class _03_Power_Set {
    public static void createsubset(int index, int arr[], List<Integer> currentNumber, List<List<Integer>> ans) {
        if (index == arr.length) {
            ans.add(new ArrayList<>(currentNumber));
            return;
        }
        currentNumber.add(arr[index]);
        createsubset(index + 1, arr, currentNumber, ans);
        currentNumber.remove(currentNumber.size() - 1);
        createsubset(index + 1, arr, currentNumber, ans);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = sc.nextInt();
        }
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> currentNumber = new ArrayList<>();
        createsubset(0, arr, currentNumber, ans);
        System.out.print("All Subsets : ");
        for (List<Integer> subset : ans) {
            System.out.print(subset + ", ");    
        }
        sc.close();
    }
}
