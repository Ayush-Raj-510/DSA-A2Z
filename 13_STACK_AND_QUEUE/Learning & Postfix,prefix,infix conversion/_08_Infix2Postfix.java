import java.util.Scanner;
import java.util.Stack;

public class _08_Infix2Postfix {

    static int priority(char ch) {
        if (ch == '+' || ch == '-') return 1;
        if (ch == '*' || ch == '/') return 2;
        if (ch == '^') return 3;
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Infix : ");
        String infix = sc.nextLine();

        String postfix = "";
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < infix.length(); i++) {
            char ch = infix.charAt(i);

            // operand (no isLetter / isDigit)
            if ((ch >= 'a' && ch <= 'z') ||
                    (ch >= 'A' && ch <= 'Z') ||
                    (ch >= '0' && ch <= '9')) {
                postfix = postfix + ch;
            }
            // opening bracket
            else if (ch == '(') {
                stack.push(ch);
            }
            // closing bracket
            else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix = postfix + stack.pop();
                }
                stack.pop(); // remove '('
            }
            // operator
            else {
                while (!stack.isEmpty() && priority(ch) <= priority(stack.peek())) {
                    postfix = postfix + stack.pop();
                }
                stack.push(ch);
            }
        }

        // pop remaining operators
        while (!stack.isEmpty()) {
            postfix = postfix + stack.pop();
        }

        System.out.println("Postfix : " + postfix);
        sc.close();
    }
    
}
