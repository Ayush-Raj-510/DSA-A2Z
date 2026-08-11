// 📘 Problem Statement (PS)
// Aapko ek Roman numeral string di jaati hai.
// Aapka task hai us Roman numeral ko equivalent integer  value me convert karna.

// ⚠️ Limitations of this Code
// 1️⃣ Invalid Roman numerals ko check nahi karta
// 2️⃣ Galat subtraction rules allow ho jaate hain
// 3️⃣ Empty string ka case handle nahi karta
// 4️⃣ Non-Roman characters ke liye error aayega

import java.util.HashMap;
import java.util.Scanner;
public class _02_Roman_to_Integer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Roman number : ");
        String s = sc.nextLine();
        s = s.toUpperCase();
        HashMap<Character, Integer> hm = new HashMap<>();
        hm.put('I', 1);
        hm.put('V', 5);
        hm.put('X', 10);
        hm.put('L', 50);
        hm.put('C', 100);
        hm.put('D',500);
        hm.put('M', 1000);
        int result = hm.get(s.charAt(s.length() - 1));
        for (int i = s.length() - 2; i >= 0; i--) {
            if (hm.get(s.charAt(i)) < hm.get(s.charAt(i + 1))) {
                result = result - hm.get(s.charAt(i));
            } else {
                result = result + hm.get(s.charAt(i));
            }
        }
        System.out.print("Integer number is : " + result);
        sc.close();
    }
}
