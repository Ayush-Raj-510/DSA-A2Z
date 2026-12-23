
import java.util.Scanner;

public class _06_Sum_Of_Array {
    
    public static int arraysum(int arr[], int index) {
        if (index == arr.length) {
            return 0;
        }
        return arr[index] + arraysum(arr, index + 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = sc.nextInt();
        }
        System.out.print("Sum of an array : " + arraysum(arr, 0));
        sc.close();
    }
}
