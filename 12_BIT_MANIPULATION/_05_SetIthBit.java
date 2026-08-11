import java.util.Scanner;

public class _05_SetIthBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        System.out.print("Enter the ith value : ");
        int i = sc.nextInt();

        // Set the i-th bit
        n = n | (1 << i);
        System.out.print("After setting ith bit : " + n);
        sc.close();
    }
}
