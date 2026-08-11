import java.util.Scanner;

public class _02_BinaryToDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter binary number: ");
        int n = sc.nextInt();
        int decimal = 0;
        int power = 0;
        while (n > 0) {
            decimal += (n % 10) * Math.pow(2, power);
            power++;
            n = n / 10;
        }
        System.out.println("Decimal : " + decimal);
        sc.close();
    }
}

// 🧪 Dry Run (Binary = 101)
// n	n%10	power	value	decimal
// 101	1	     0	    1×2⁰ = 1	1
// 10	0	     1	    0×2¹ = 0	1
// 1	1	     2	    1×2² = 4	5