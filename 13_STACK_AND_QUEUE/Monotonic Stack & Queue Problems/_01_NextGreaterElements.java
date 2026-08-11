// 📌 Problem Statement (Hinglish)
// Tumhe ek integer array diya gaya hai jisme N elements hain.
// Tumhara kaam hai har element ke liye uska Next Greater Element find karna.
// 👉 Next Greater Element ka matlab:
// Array mein kisi element ke right side mein jo pehla bada element mile, wahi uska Next Greater Element hoga.
// Agar right side mein koi bhi bada element nahi milta, toh uski jagah -1 print karna hai.


import java.util.Scanner;
import java.util.Stack;
public class _01_NextGreaterElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size of the Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter "+i+"th index : ");
            arr[i] = sc.nextInt();
        }
        int nge[]=new int[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.empty() && stack.peek() <= arr[i]) {
                stack.pop();
            }
            if (stack.empty()) {
                nge[i] = -1;
            } else {
                nge[i] = stack.peek();
            }
            stack.push(arr[i]);
        }
        System.out.println("Next greater elements array : ");
        for (int i = 0; i < n; i++) {
            System.out.print(nge[i] + " ");
        }
        sc.close();

    }
}
