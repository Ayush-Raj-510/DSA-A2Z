import java.util.Scanner;

public class _01_Digit2Binary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a digit : ");
        int n = sc.nextInt();
        sc.close();
        if (n == 0) {
            System.out.println("Binary : 0");
            return;
        }
        String res = "";
        while (n > 0) {
            res += (n % 2); // no if-else
            n = n / 2;
        }

        // reverse using StringBuilder
        String binary = new StringBuilder(res).reverse().toString();
        System.out.println("Binary : " + binary);
    }
}


// Example:
// Agar n = 10

// n	n % 2	res
// 10	0	"0"
// 5	1	"01"
// 2	0	"010"
// 1	1	"0101"
// 4️⃣ n = n / 2;

// Har step pe number ko 2 se divide kar diya

// Taaki next binary digit mil sake

// Eventually n 0 ho jaata hai → loop stop
