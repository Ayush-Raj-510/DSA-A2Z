// sum of n digits using recursion (functional method)

import java.util.Scanner;
public class _05_Sum_of_first_N_Number {
        static int sum(int n){
          if (n == 0) {
            return 0;
        }
        return n + sum(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the No. : ");
        int n = sc.nextInt();
        System.out.print("sum : "+ sum(n));
        sc.close();
        
    }
}
