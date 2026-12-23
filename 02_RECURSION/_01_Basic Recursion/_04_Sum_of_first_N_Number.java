
// sum of n digits using recursion parameterised method

import java.util.Scanner;
public class _04_Sum_of_first_N_Number {
      static void sum(int n,int sum){
          if (n < 1) {
            System.out.print("sum : "+sum);
            return;
        }
        sum(n-1, sum+n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the No. : ");
        int n = sc.nextInt();
        sum(n,0);
        sc.close();
        
    }
}
