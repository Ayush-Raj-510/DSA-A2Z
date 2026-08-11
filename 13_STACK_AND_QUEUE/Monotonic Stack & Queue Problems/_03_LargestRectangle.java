// 📌 Problem Statement: Largest Rectangle in Histogram
// You are given an array arr[] of size n, where each element represents the height of a bar in a histogram.
// Each bar has:
// Width = 1
// Height = arr[i]
// Your task is to find the area of the largest rectangle that can be formed using one or more consecutive bars.
// Return the maximum rectangular area possible.

import java.util.Scanner;
import java.util.Stack;
public class _03_LargestRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int n = sc.nextInt(); // size of histogram
        int arr[] = new int[n]; // array to store heights
        for (int i = 0; i < n; i++) {
            System.out.print("Enter height of " + i + "th index: ");
            arr[i] = sc.nextInt(); // input each bar height
        }
        Stack<Integer> stack = new Stack<>();
        int maxarea = 0;
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[i] < arr[stack.peek()]) {
                int height = arr[stack.pop()];
                int width;
                if (stack.isEmpty()) {
                    width = i;
                } else {
                    width = i - stack.peek() - 1;
                }
                int area = height * width;
                if (area > maxarea) {
                    maxarea = area;
                }
            }
            stack.push(i);
        }
        while (!stack.isEmpty()) {
            int height = arr[stack.pop()];
            int width;
            if (stack.isEmpty()) {
                width = n;
            } else {
                width = n - stack.peek() - 1;
            }
            int area = height * width;
            if (area > maxarea) {
                maxarea = area;
            }
        }
        System.out.print("Maximum area is : " + maxarea);
        sc.close();
    }
}
