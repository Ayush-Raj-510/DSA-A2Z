// REMOVE THE DUPLICATES FROM THE ARRAY
// IT WILL ONLY WORK ON SORTED ARRAY IF THE ARRAY IS NOT SORTED THEN CODE IS INCORRECT
import java.util.Scanner;
public class _06_Remove_duplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements of the array");
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = sc.nextInt();
        }
        int i = 0;
        for (int j = 1; j < n; j++) {
            if (arr[i] != arr[j]) {
                arr[i + 1] = arr[j];
                i++;
            }
        }
        int uniqueCount = i + 1;
        System.out.println("\nNumber of unique elements : " + uniqueCount);

        System.out.print("Array after removing duplicates: ");
        for (int k = 0; k < uniqueCount; k++) {
            System.out.print(arr[k] + " ");
        }
        sc.close();
    }
}
