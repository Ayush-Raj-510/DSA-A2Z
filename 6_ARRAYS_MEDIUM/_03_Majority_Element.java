import java.util.Scanner;

public class _03_Majority_Element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size of Array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter Elements of the Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        // Moore Voting Algorithm
        int count = 0;
        int element = 0; 
        for (int i = 0; i < arr.length; i++) {
            if (count == 0) {
                element = arr[i];
                count = 1;
            } else if (arr[i] == element) {
                count++;
            } else {
                count--;
            }
        }
        // Verification step
        int count1 = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == element) {
                count1++;
            }
        }
        if (count1 > arr.length / 2) {
            System.out.println("Majority Element: " + element);
            System.out.println("No. of times it appears : " + count1);
        } else {
            System.out.println("Element does not present");
        }
        sc.close();
    }
    
}
