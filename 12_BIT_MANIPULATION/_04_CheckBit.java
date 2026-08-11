// Check if the i-th bit is set or not

// 🧩 Problem Statement 
// Ek integer N diya gaya hai aur ek integer i diya gaya hai.
// Aapko check karna hai ki number N ka i-th bit SET hai ya NOT SET.
// Agar i-th bit = 1 ho → SET bit
// Agar i-th bit = 0 ho → NOT SET bit

import java.util.Scanner;
public class _04_CheckBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the digit : ");
        int n = sc.nextInt();
        System.out.print("Enter the ith value : ");
        int i = sc.nextInt();
        if (((n >> i) & 1) == 0) {
            System.out.print("It is not a set");
        }
        else {
            System.out.print("It is a set");
        }
        sc.close();
    }
}
