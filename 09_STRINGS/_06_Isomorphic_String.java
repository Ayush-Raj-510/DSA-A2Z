// 📘 Problem Statement (PS) – Hinglish
// Humein do strings first aur second di gayi hain.
// Humein check karna hai ki dono strings isomorphic hain ya nahi.
// Isomorphic ka matlab:
// First string ka har character, second string ke ek hi character se map ho
// Ek character do alag characters se map nahi hona chahiye
// Koi do characters same character par map nahi hone chahiye
// Characters ka order same rehna chahiye


import java.util.HashMap;
import java.util.Scanner;

public class _06_Isomorphic_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string : ");
        String first = sc.nextLine();
        System.out.print("Enter second string : ");
        String second = sc.nextLine();
        sc.close();
        if (first.length() != second.length()) {
            System.out.print("Strings are NOT isomorphic");
            return;
        }
        HashMap<Character, Character> map1 = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();
        for (int i = 0; i < first.length(); i++) {
            char ch1 = first.charAt(i);
            char ch2 = second.charAt(i);
            // s -> t mapping
            if (map1.containsKey(ch1)) {
                if (map1.get(ch1) != ch2) {
                    System.out.print("Strings are NOT isomorphic");
                    return;
                }
            } else {
                map1.put(ch1, ch2);
            }
            // t -> s mapping
            if (map2.containsKey(ch2)) {
                if (map2.get(ch2) != ch1) {
                    System.out.print("Strings are NOT isomorphic");
                    return;
                }
            } else {
                map2.put(ch2, ch1);
            }
        }
        System.out.print("Strings are Isomorphic");
        
    }
}
