// 🔢 Two Sum Problem
// Tumhe ek array diya hai aur ek target sum.
// Tumhe batana hai ki kaun se 2 numbers ka sum target ke barabar hai.
// it will only work on sorted array


public class _01_TwoSumSorted {
    public static boolean twoSum(int[] arr, int target) {
        int left = 0, right = arr.length - 1;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) return true;
            else if (sum < target) left++;
            else right--;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6, 10};
        int target = 8;
        System.out.println(twoSum(arr, target));
    }
}

