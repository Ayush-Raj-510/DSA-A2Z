import java.util.Scanner;

public class _07_Anagram_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string : ");
        String first = sc.nextLine();
        System.out.print("Enter second string : ");
        String second = sc.nextLine();
        boolean isanagram = true;
        first = first.toLowerCase();
        second = second.toLowerCase();
        if (first.length() != second.length()) {
            System.out.println("Strings are NOT equal hence ");
            isanagram = false;
        } else {
            int count[] = new int[26];
            for (int i = 0; i < first.length(); i++) {
                count[first.charAt(i) - 'a']++;
            }
            for (int i = 0; i < second.length(); i++) {
                count[second.charAt(i) - 'a']--;
            }
            for (int i = 0; i < count.length; i++) {
                if (count[i] != 0) {
                    isanagram = false;
                }
            }
        }
        if (isanagram) {
            System.out.print("Strings are anagram");
        } else {
            System.out.print("Strings are not anagram");
        }
        sc.close();
    }
}
