import java.util.Scanner;
public class _05_all_divisors_no {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = Sc.nextInt();
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + ", ");
            }
        }
        Sc.close();
    }
}
