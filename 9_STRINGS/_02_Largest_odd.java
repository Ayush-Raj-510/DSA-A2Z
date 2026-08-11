// 📌 Problem Statement (PS)
// Aapko ek number string ke form mein diya gaya hai.
// Aapka task hai string ka sabse bada (largest) odd number nikalna, jo string ke prefix se ban sakta ho.
// 🔹 Agar koi odd number possible na ho, toh “odd number not present” print karna hai.

// Limitations (Important)
// ❌ Sirf prefix allow karta hai : Beech ke digits hata kar number nahi bana sakte
// ❌ Non-numeric characters handle nahi karta : Input sirf digits (0–9) hona chahiye
// ❌ Negative numbers support nahi : -123 jaise input ke liye kaam nahi karega
// ❌ Decimal numbers allowed nahi : 12.35 invalid input hai
// ❌ Leading spaces / symbols handle nahi : Input clean hona chahiye



import java.util.Scanner;
public class _02_Largest_odd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        boolean found = false;
        String s = sc.nextLine();
        for (int i = s.length() - 1; i >= 0; i--) {
            int digit = s.charAt(i) - '0';
            if (digit % 2 == 1) {
                System.out.println(s.substring(0, i + 1));
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.print("odd number not present");
        }
        sc.close();
    }
}
