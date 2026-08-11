import java.util.Scanner;
public class _02_Smallest_No {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter Size of Array : ");
        int n = Sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter Elements of the Array : ");
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = Sc.nextInt();
        }
        int small = arr[0];
        int pos = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < small) {
                small = arr[i];
                pos = i;
            }
        }
        System.out.print("Smallest Number in An array is : " + small);
        System.out.println();
        System.out.print("And its position is : " + pos);
        Sc.close();
    }
}
