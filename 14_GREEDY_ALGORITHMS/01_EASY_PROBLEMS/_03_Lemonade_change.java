// Problem Statement – Lemonade Change
// Ek lemonade stand par har lemonade ki price $5 hai. Customers ek queue (line) me aate hain aur payment $5, $10, ya $20 bill se karte hain.
// Tumhe har customer ko sahi change dena hai taki transaction successful ho jaye. Initially tumhare paas koi change nahi hai.
// Rules:
// Agar customer $5 deta hai → koi change dene ki zarurat nahi.
// Agar customer $10 deta hai → tumhe $5 change dena padega.
// Agar customer $20 deta hai → tumhe $15 change dena padega.
// Change dene ke do tarike ho sakte hain:
// $10 + $5
// $5 + $5 + $5
// Tumhe ek array bills[] diya gaya hai jisme bills[i] i-th customer ka bill batata hai.
// Tumhe check karna hai ki kya tum har customer ko correct change de sakte ho ya nahi.
// Agar sab customers ko change dena possible hai → return true
// Agar kisi point par change dena possible nahi hai → return false


import java.util.Scanner;
public class _03_Lemonade_change {

    static boolean check(int arr[]) {
        int five = 0;
        int ten = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 5) {
                five = five + 1;
            } else if (arr[i] == 10) {
                if (five > 0) {
                    five = five - 1;
                    ten = ten + 1;
                } else {
                    return false;
                }
            } else {
                if (ten >= 1 && five >= 1) {
                    ten = ten - 1;
                    five = five - 1;
                } else if (five >= 3) {
                    five = five - 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        int n = sc.nextInt();
        int bills[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + "th index : ");
            bills[i] = sc.nextInt();
        }
        System.out.println("Is it able to return change to every customer : "+check(bills));
        sc.close();
    }
}
