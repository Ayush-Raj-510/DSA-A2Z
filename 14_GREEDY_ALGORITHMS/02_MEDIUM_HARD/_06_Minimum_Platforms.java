// Minimum number of platforms required in a railway station
// Ek railway station par kai trains aati aur jaati hain. Har train ka arrival time aur departure time diya hua hai. Jab tak train station par hai, usko ek platform chahiye.
// Agar ek train ka arrival time kisi dusri train ke departure time se pehle ya same time par hai, to dono trains ek hi time par station par hongi aur unhe alag platforms chahiye.
// Tumhe minimum number of platforms find karne hain jisse sabhi trains ko station par bina delay ke handle kiya ja sake.


import java.util.Arrays;
import java.util.Scanner;
public class _06_Minimum_Platforms {

    public static int minplatforms(int arr[], int dep[]) {
        Arrays.sort(arr);
        Arrays.sort(dep);
        int count = 0;
        int maxcount = 0;
        int i=0;
        int j=0;
        while (i < arr.length && j < dep.length) {
            if (arr[i] <= dep[j]) {
                count++;
                i = i + 1;
            } else {
                count--;
                j = j + 1;
            }
            maxcount = Math.max(maxcount, count);
        }
        return maxcount;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        int dep[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter arrival time of " + i + "th index : ");
            arr[i] = sc.nextInt();
            System.out.print("Enter departure time of " + i + "th index : ");
            dep[i] = sc.nextInt();
        }
        System.out.print("Minimum No. of platforms required : " + minplatforms(arr, dep));
        sc.close();
    }
}
