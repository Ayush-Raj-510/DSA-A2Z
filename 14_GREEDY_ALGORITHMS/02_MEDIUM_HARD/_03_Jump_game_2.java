// Problem Statement (PS) – Jump Game II 
// Tumhe ek integer array arr diya gaya hai jisme har element arr[i] represent karta hai ki tum us index se maximum kitne steps aage jump kar sakte ho.
// Tum array ke first index (index 0) se start karte ho.
// Har position i par tum 1 se arr[i] steps tak jump kar sakte ho.
// Tumhara task hai last index tak pahunchne ke liye minimum number of jumps find karna.
// ⚠ Ye guarantee diya gaya hai ki tum hamesha last index tak pahunch sakte ho.



import java.util.Scanner;
public class _03_Jump_game_2 {

    static int jump(int arr[]) {
        int l = 0;
        int r = 0;
        int jumps = 0;
        while (r < arr.length - 1) {
            int farthest = 0;
            for (int i = l; i <= r; i++) {
                farthest = Math.max(farthest, i + arr[i]);
            }
            l = r + 1;
            r = farthest;
            jumps = jumps + 1;
        }
        return jumps;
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
        System.out.print("Minimum Jumps Taken : " + jump(arr));
        sc.close();
    }
}
