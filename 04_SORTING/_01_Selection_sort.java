import java.util.Scanner;
public class _01_Selection_sort {
    public static void selection(int arr[], int n) {
        for (int i = 0; i < arr.length - 2; i++) {
            int min_index = i;
            for (int j = i; j <= arr.length - 1; j++) {
                if (arr[j] < arr[min_index]) {
                    min_index = j;
                }
            }
            int temp = arr[min_index];
            arr[min_index] = arr[i];
            arr[i] = temp;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = sc.nextInt();
        }
        selection(arr, n);
        System.out.print("Sorted array : ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " , ");
        }
        sc.close();
    }
}
