// 📌 Problem Statement (PS)
// Humein ek string s di jaati hai jisme:
// Starting mein spaces ho sakti hain , Ending mein spaces ho sakti hain , Words ke beech multiple spaces ho sakti hain
// 🔹 Task:
// String ke words ka order reverse karna hai,Words ke beech sirf ek space hona chahiye,Koi bhi leading ya trailing space nahi honi chahiye


// 🧠 Approach (Two Pointer Approach)
// 🔑 Main Idea
// String ko right se left traverse karenge
// Extra spaces ko ignore karenge
// Har word ko identify karke result mein add karenge


import java.util.Scanner;
public class _01_Reverse_Words {
    public static String Reveresewords(String s) {
        StringBuilder ans = new StringBuilder();
        int i = s.length() - 1;
        while (i >= 0) {
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }
            if (i < 0) {
                break;
            }
            int end = i;
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }
            int start = i + 1;
            for (int j = start; j <= end; j++) {
                ans.append(s.charAt(j));
            }
            ans.append(' ');
        }
        if (ans.length() > 0) {
            ans.deleteCharAt(ans.length() - 1);
        }
        return ans.toString();

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string : ");
        String st = sc.nextLine();
        String result = Reveresewords(st);
        System.out.print("Reversed words string : " + result);
        sc.close();
    }
}
