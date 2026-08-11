// Problem Statement (PS) – Jump Game 1 
// Problem:
// Tumhe ek integer array arr diya gaya hai jisme har element represent karta hai ki us index se tum maximum kitna jump kar sakte ho.
// Tum array ke first index (index 0) se start karte ho.
// Har position i par value arr[i] batati hai ki tum waha se maximum arr[i] steps aage jump kar sakte ho.
// Tumhe check karna hai ki kya tum last index tak pahunch sakte ho ya nahi.
// Agar last index tak pahunch sakte ho to true print karo, warna false print karo.


import java.util.Scanner;
public class _02_Jump_game_1 {

    static boolean jump(int arr[]) {
        int maxindx = 0;
        for (int i = 0; i < arr.length; i++) {
            if (i > maxindx) {
                return false;
            }
            maxindx = Math.max(maxindx, i + arr[i]);
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + "th index : ");
            arr[i] = sc.nextInt();
        }
        if (jump(arr)) {
            System.out.println("You can reach the last index");
        } else {
            System.out.println("You cannot reach the last index");
        }
        sc.close();
    }
}

