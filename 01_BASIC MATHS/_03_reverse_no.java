import java.util.Scanner;

public class _03_reverse_no {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        int sign = (n < 0) ? -1 : 1;   // store sign
        n = Math.abs(n);              // make number positive

        int revn = 0;
        while (n > 0) {
            int ld = n % 10;
            revn = (revn * 10) + ld;
            n = n / 10;
        }

        revn = revn * sign;           // re-apply sign
        System.out.print("Reverse no : " + revn);

        sc.close();
    }
}
