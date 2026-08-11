import java.util.Scanner;
public class _02_count_digits {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = Sc.nextInt();
        int count = 0;
        while (n > 0) {
            count = count + 1;
            n = n / 10;
        }
        System.out.print("No. of digits : " + count);
        Sc.close();
    }
}
