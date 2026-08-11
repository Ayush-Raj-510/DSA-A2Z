// Intersection of two sorted arrays with duplicates
// Works only if arrays are sorted
// arr1 = 1 2 2 4 5
// arr2 = 2 2 3 5
// Output = 2 2 5


import java.util.Scanner;
public class _12_Intersection_Sorted_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the first array : ");
        int n1 = sc.nextInt();
        int arr1 [] = new int[n1];
        for (int i = 0; i < arr1.length; i++) {
            System.out.print("Enter " + i + " index : ");
            arr1[i] = sc.nextInt();
        }
        System.out.print("Enter size of the second array : ");
        int n2 = sc.nextInt();
        int arr2 [] = new int[n2];
        for (int i = 0; i < arr2.length; i++) {
            System.out.print("Enter " + i + " index : ");
            arr2[i] = sc.nextInt();
        }
        System.out.print("Intersection : ");
        int i = 0, j = 0;
        while (i < n1 && j < n2) {
            if (arr1[i] < arr2[j]) {
                i++;
            } else if (arr1[i] > arr2[j]) {
                j++;
            } else {
                System.out.print(arr1[i] + ", ");
                i++;
                j++;
            }
        }
        sc.close();
    }
}
