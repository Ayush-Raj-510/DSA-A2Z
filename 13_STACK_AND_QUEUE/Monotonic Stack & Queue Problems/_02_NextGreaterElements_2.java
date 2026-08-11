// 📌 Problem Statement (PS)
// Tumhe ek array diya gaya hai.
// Har element ke liye:
// 👉 Uske right side me jo pehla bada element mile, usko print karo.
// 👉 Agar koi bada element nahi mile → -1 print karo.
// ⚠️ Important: Ye circular array hai.
// Matlab:
// Last element ke baad fir se array ka first element consider hoga.
// 🔹 Example  Input: [1, 2, 1]  Output:  [2, -1, 2]
// Explanation:
// 1 → right me 2 bada hai → 2
// 2 → koi bada nahi → -1
// last 1 → circular me 2 bada hai → 2

import java.util.Scanner;
import java.util.Stack;
public class _02_NextGreaterElements_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size of the Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + "th index : ");
            arr[i] = sc.nextInt();
        }
        int nge[] = new int[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = 2 * n - 1; i >= 0; i--) {
            while (!stack.empty() && stack.peek() <= arr[i % n]) {
                stack.pop();
            }
            if (i < n) {
                if (stack.empty()) {
                    nge[i] = -1;
                } else {
                    nge[i] = stack.peek();
                }
            }
            stack.push(arr[i % n]);
        }
        System.out.println("Next greater elements array : ");
        for (int i = 0; i < n; i++) {
            System.out.print(nge[i] + " ");
        }
        sc.close();
    }
}