
// print name n times using recursion

import java.util.Scanner;

public class _02_q1 {
    static void name(int i,int n){
        if (i > n) {
            return;
        }
        System.out.println("Ayush raj");
        name(i+1, n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no. you want to print the name : ");
        int n = sc.nextInt();
        name(1, n);
        sc.close();
        
    }
}
