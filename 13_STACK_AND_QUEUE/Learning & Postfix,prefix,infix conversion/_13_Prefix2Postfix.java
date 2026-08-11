// Limitation : this code works only if you give valid prefix expression
import java.util.Scanner;
import java.util.Stack;
public class _13_Prefix2Postfix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter prefix : ");
        String prefix = sc.nextLine();
        Stack<String> stack = new Stack<>();
        for (int i = prefix.length() - 1; i >= 0; i--) {
            char ch = prefix.charAt(i);
            if ((ch >= 'a' && ch <= 'z') ||
                    (ch >= 'A' && ch <= 'Z') ||
                    (ch >= '0' && ch <= '9')) {
                stack.push(String.valueOf(ch));
            } else {
                String t1 = stack.pop();
                String t2 = stack.pop();
                String con = t1 + t2 + ch;
                stack.push(con);
            }
        }
        System.out.print("Postfix : " + stack.pop());
        sc.close();
    }
}
