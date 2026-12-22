import java.util.Scanner;
public class _07_Reverse_String {
    public static void reverse(char s[], int left, int right) {
        if (left >= right) {
            return;
        }
        char temp = s[left];
        s[left] = s[right];
        s[right] = temp;
        reverse(s, left + 1, right - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string : ");
        String str = sc.nextLine();
        char s[] = str.toCharArray();
        reverse(s, 0, s.length - 1);
        System.out.print("Reversed String : ");
        System.out.println(s);
        sc.close();
    }
}
