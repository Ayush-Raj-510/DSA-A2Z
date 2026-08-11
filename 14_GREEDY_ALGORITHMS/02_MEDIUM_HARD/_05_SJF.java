// Problem Statement (SJF Scheduling) 
// CPU scheduling me Shortest Job First (SJF) ek algorithm hai jisme jo process ka burst time sabse kam hota hai usse sabse pehle execute kiya jata hai.
// Tumhe n jobs/processes diye gaye hain aur har job ka burst time diya hai. Sabhi processes time 0 par arrive hoti hain.
// Tumhe SJF scheduling apply karke average waiting time calculate karna hai.
// Waiting Time:
// Kisi process ko CPU milne se pehle jitna time wait karna padta hai.

import java.util.Arrays;
import java.util.Scanner;

public class _05_SJF {

    public static int sjf(int arr[], int n) {
        Arrays.sort(arr);
        int currenttime = 0;
        int waitingtime = 0;
        for (int i = 0; i < arr.length; i++) {
            waitingtime = waitingtime + currenttime;
            currenttime = currenttime + arr[i];
        }
        return (waitingtime / n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size of the array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + "th index : ");
            arr[i] = sc.nextInt();
        }
        System.out.print("Average time for each job : " + sjf(arr, n));
        sc.close();
    }
}
