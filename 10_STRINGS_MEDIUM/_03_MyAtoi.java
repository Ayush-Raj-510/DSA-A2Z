// String to Integer (atoi)
// Ek string di hui hoti hai. Aapko us string ko 32-bit signed integer me convert karna hai, bilkul atoi function ki tarah.
// Rules ye hain:
// String ke starting ke spaces ignore karne hain
// Agar pehla non-space character ‘+’ ya ‘-’ ho, to usko sign maana jayega
// Uske baad jo continuous digits (0–9) hain, unse number banana hai
// Jaise hi koi non-digit character aaye, conversion stop ho jayega
// Agar koi valid number na mile, to 0 return karna hai
// Agar number integer range se bahar chala jaye
// 2147483647 se zyada → return 2147483647
// -2147483648 se kam → return -2147483648



import java.util.Scanner;
public class _03_MyAtoi {
    public static int myatoi(String s) {
        int i = 0;
        long num = 0;
        int length = s.length();
        int sign = 1;

        while (i < length && s.charAt(i) == ' ') {
            i++;
        }

        if (i < length && s.charAt(i) == '-') {
            sign = -1;
            i++;
        }
        else if (i < length && s.charAt(i) == '+') {
            i++;
        }

        while (i < length && Character.isDigit(s.charAt(i))) {
            num = num * 10 + (s.charAt(i) - '0');
            if (sign * num >= Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (sign * num <= Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            i++;
        }
        return (int) (sign * num);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String : ");
        String s = sc.nextLine();
        System.out.print(myatoi(s));
        sc.close();
    }
}
