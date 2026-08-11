import java.util.Scanner;
import java.util.Stack;

public class _09_Infix2prefix {

    public static int priority(char ch) {
        if (ch == '+' || ch == '-') {
            return 1;
        }
        if (ch == '*' || ch == '/') {
            return 2;
        }
        if (ch == '^') {
            return 3;
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter infix : ");
        String infix = sc.nextLine();
        String reverse = "";
        for (int i = infix.length() - 1; i >= 0; i--) {
            reverse = reverse + infix.charAt(i);
        }
        String modified = "";
        for (int i = 0; i < reverse.length(); i++) {
            char ch = reverse.charAt(i);
            if (ch == '(') {
                modified = modified + ')';
            } else if (ch == ')') {
                modified = modified + '(';
            } else {
                modified = modified + ch;
            }
        }
        Stack<Character> stack = new Stack<>();
        String postfix = "";
        // Step 3: Convert modified infix to postfix
        for (int i = 0; i < modified.length(); i++) {
            char ch = modified.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                postfix += ch;
            } else if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix += stack.pop();
                }
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else { // operator
                while (!stack.isEmpty() &&
                        (priority(ch) < priority(stack.peek()) ||
                                (priority(ch) == priority(stack.peek()) && ch != '^'))) {
                    postfix += stack.pop();
                }
                stack.push(ch);  
            }
        }
        // Pop remaining operators
        while (!stack.isEmpty()) {
            postfix += stack.pop();
        }

        // Step 4: Reverse postfix to get prefix
        String prefix = "";
        for (int i = postfix.length() - 1; i >= 0; i--) {
            prefix += postfix.charAt(i);
        }
        System.out.print("Prefix: " + prefix);
        sc.close();
        
    }
}
