// Limitation : this code works only if you give valid postfix expression

import java.util.Scanner;
import java.util.Stack;
public class _12_Postfix2Prefix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter postfix : ");
        String postfix = sc.nextLine();
        Stack<String> stack = new Stack<>();
        for (int i = 0; i < postfix.length(); i++) {
            char ch = postfix.charAt(i);
            if ((ch >= 'a' && ch <= 'z') ||
                    (ch >= 'A' && ch <= 'Z') ||
                    (ch >= '0' && ch <= '9')) {
                stack.push(String.valueOf(ch));
            } else {
                String t1 = stack.pop();
                String t2 = stack.pop();
                String con = ch + t2 + t1;
                stack.push(con);
            }
        }
        System.out.print("Prefix : " + stack.pop());
        sc.close();
    }
}
