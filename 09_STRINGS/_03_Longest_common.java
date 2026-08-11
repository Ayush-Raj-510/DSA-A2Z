// 📌 Problem Statement (PS): Longest Common Prefix (Hinglish)

// Tumhe ek single line input diya jaayega jisme multiple strings comma ( , ) se separated hongi.
// Tumhara task hai sabhi strings ka longest common starting prefix nikalna.

// Agar koi bhi common prefix exist nahi karta, toh empty string print karni hai.


import java.util.Arrays;
import java.util.Scanner;
public class _03_Longest_common {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string separated by comma ");
        String s = sc.nextLine();
        String arr[] = s.split(",");
        Arrays.sort(arr);
        String first = arr[0];
        String last = arr[arr.length - 1];
        int index = 0;
        while (index < first.length() && index < last.length()) {
            if (first.charAt(index) == last.charAt(index)) {
                index++;
            } else {
                break;
            }
        }
        String lcp = first.substring(0, index);
        System.out.println("Longest Common Prefix: " + lcp);
        sc.close();
    }
}
