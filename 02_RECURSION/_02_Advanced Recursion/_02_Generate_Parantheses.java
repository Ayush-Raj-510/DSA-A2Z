// Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.

// Example 1:
// Input: n = 3
// Output: ["((()))","(()())","(())()","()(())","()()()"]

// Example 2:
// Input: n = 1
// Output: ["()"]
 


import java.util.*;
public class _02_Generate_Parantheses {
    public static void createParantheses(int n, int open, int close, String str, List<String> ans) {
        if (str.length() == 2 * n) {
            ans.add(str);
            return;
        }
        if (open < n) {
            createParantheses(n, open + 1, close, str + "(", ans);
        }
        if (close < open) {
            createParantheses(n, open, close + 1, str + ")", ans);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of pairs : ");
        int n = sc.nextInt();
        List<String> ans = new ArrayList<>();
        createParantheses(n, 0, 0, "", ans);
        System.out.print("Valid and possible parentheses : ");
        System.out.print(ans);
        sc.close();
    }
}
