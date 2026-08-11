// 📌 Problem Statement (PS)
// Tumhe ek valid parentheses string di gayi hai.
// Har primitive parentheses string ke outermost brackets remove karne hain aur final string print karni hai.


// ⚠️ Limitations
// ❌ Ye code sirf valid parentheses strings ke liye kaam karta hai
// ❌ Agar input invalid hua (jaise (() ya ())) to wrong output aayega
// ❌ Sirf ( aur ) handle karta hai, dusre characters nahi
// ❌ Nested structure pe dependent hai, random brackets pe fail ho sakta hai

import java.util.Scanner;
public class _05_Remove_parentheses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string : ");
        String s = sc.nextLine();
        StringBuilder ans = new StringBuilder();
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ')') {
                count--;
            }
            if (count != 0) {
                ans.append(s.charAt(i));
            }
            if (s.charAt(i) == '(') {
                count++;
            }
        }
        System.out.print(ans);
        sc.close();
    }
}
