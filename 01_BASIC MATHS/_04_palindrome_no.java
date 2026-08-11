// A palindrome number is a number that remains the same when its digits are reversed. In simpler terms, it reads the same forwards
// and backward. For example, 121, 1331, and 4554 are palindrome numbers. 

import java.util.Scanner;
public class _04_palindrome_no {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int orgn = Sc.nextInt();
        int temp = orgn;
        int revn = 0;
        while (orgn > 0) {
            int ld = orgn % 10;
            revn = (revn * 10) + ld;
            orgn = orgn / 10;
        }
        if (temp == revn) {
            System.out.print("It is a palindrome number");
        }
        else {
          System.out.print("It is not a palindrome number");  
        } 
        Sc.close();
    }
}
