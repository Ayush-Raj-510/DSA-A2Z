import java.util.Scanner;

public class _01_Number_Hashing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " elements : ");
            arr[i] = sc.nextInt();
        }
        int[] hash = new int[15];  // All values automatically initialized to 0

        for (int i = 0; i < n; i++) {
            hash[arr[i]] += 1;
        }
        int q = 5;
        while (q > 0) {
            System.out.print("Enter the number(under 15) you want to see how many times it present in an array : ");
            int num = sc.nextInt();
            System.out.println("No. of elements : " + hash[num]);
        }
        sc.close();
    }
}
