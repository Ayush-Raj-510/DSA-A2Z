import java.util.Scanner;

public class _01_Extracting_digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number ");
        int n = sc.nextInt();
        while (n > 0) {
            int ld = n % 10;
            System.out.print(ld + ", ");
            n = n / 10;
        }
        sc.close();
    }
}
