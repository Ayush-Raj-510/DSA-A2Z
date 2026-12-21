
// print 1 to n lineraly using recursion

import java.util.Scanner;
public class _02_q2 {
    static void no(int i,int n){
        if (i > n) {
            return;
        }
        System.out.println(i);
        no(i+1, n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the last no. : ");
        int n = sc.nextInt();
        no(1, n);
        sc.close();
        
    }
}
