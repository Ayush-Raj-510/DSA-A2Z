import java.util.Scanner;
public class _01_Accesing_Array {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter Size of Array");
        int n = Sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter Elements of the Array : ");
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = Sc.nextInt();
        }
        System.out.print("Array is : ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + ", ");
        }
        Sc.close();
    }
}
