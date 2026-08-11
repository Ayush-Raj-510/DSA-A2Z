import java.util.Scanner;
public class _01_Maximum_depth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string : ");
        String s = sc.nextLine();
        int maxm = 0;
        int count = 0;
        for (int i = 0; i < s.length(); i++) {        
            if (s.charAt(i) == '(') {
                count++;
                if (count > maxm) {
                    maxm = count;
                }
            }
            if (s.charAt(i) == ')') {
                count--;
            }

        }
        System.out.print("Maximum Nesting Depth of the Parentheses is : " + maxm);
        sc.close();
    }
}
