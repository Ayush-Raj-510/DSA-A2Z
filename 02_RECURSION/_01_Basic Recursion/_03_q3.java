
// print from n to 1 

import java.util.Scanner;
public class _03_q3 {
      static void no(int i,int n){
        if (i < 1) {
            return;
        }
        System.out.println(i);
        no(i-1, n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the last no. (in reverse) : ");
        int n = sc.nextInt();
        no(n,n);
        sc.close();
        
    }
}
