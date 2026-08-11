import java.util.Scanner;

public class _02_Character_Hashing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your string: ");
        String s = sc.nextLine();
        // Create a hash array for all ASCII characters (256 possible)
        int hash[] = new int[255];
        // Count frequency of each character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            hash[ch]++;
        }
        int q = 1;
        while (q > 0) {
            System.out.print("Enter a character to find its frequency: ");
            char c = sc.next().charAt(0);
            System.out.println("Count of '" + c + "' is: " + hash[c]);
        }
        sc.close();
    }
}

