// 📌 Problem Statement (PS)
// Humein do strings s aur goal di gayi hain. Humein check karna hai ki kya string s, kuch left shifts perform karne ke baad goal ban 
// sakti hai ya nahi.
// 🔁 Left shift ka matlab:
// String ka pehla character hata kar last mein laga dena.
// Example: s = "abcde" → "bcdea" → "cdeab"

// 🧠 Approach
// Agar s aur goal ki length same nahi hai → return false
// Ek nayi string banao: s + s
// Agar goal, (s + s) ke andar mil jaaye → true, warna false
// 👉 Logic: s + s mein s ki saari rotations hoti hain

// 🚫 Limitations
// Case-sensitive hai : "Abc" aur "abc" alag treat honge
// Same length compulsory : Agar lengths same nahi → rotation possible hi nahi

import java.util.Scanner;
public class _04_String_Rotation {
    public static boolean stringrotationcheck(String first,String Second){
        if (first.length() != Second.length()) {
            return false;
        }
        return (first + first).contains(Second);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string : ");
        String first = sc.nextLine();
        System.out.print("Enter goal string : ");
        String goal = sc.nextLine();
        System.out.print(stringrotationcheck(first, goal));
        sc.close();
    }
}
