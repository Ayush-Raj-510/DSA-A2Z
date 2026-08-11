// 🟢 PS: Rotate a Matrix by 90 Degree (Clockwise)
// 📌 Problem kya keh raha hai?
// Tumhe ek 2D matrix (array) diya gaya hai,
// aur tumhe us matrix ko 90 degree clockwise rotate karna hai.

// Limitation	Explanation
// Only square matrix	(rows and cols must be equal)
// Rectangular not allowed	(index out of bounds)
// Fixed angle	(only 90° rotation)


import java.util.Scanner;
public class _08_Rotate_Matrix_90 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("NOTE : Enter rows and cols must be equal ");
        System.out.print("Enter rows of the matrix : ");
        int row = sc.nextInt();
        System.out.print("Enter cols of the matrix : ");
        int col = sc.nextInt();
        int arr[][] = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print("Enter element at index [" + i + "][" + j + "]: ");
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Matrix/array you given : ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.printf("%4d", arr[i][j]);
            }
            System.out.println();
        }
        // matrix transpose
        for (int i = 0; i < row; i++) {
            for (int j = i; j < col; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        // reverse each row
        for (int i = 0; i < row; i++) {
            int left = 0;
            int right = row - 1;
            while (left < right) {
                int temp = arr[i][left];
                arr[i][left] = arr[i][right];
                arr[i][right] = temp;
                right--;
                left++;
            }
        }
        System.out.println("Matrix/array after rotate 90 degree ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.printf("%4d", arr[i][j]);
            }
            System.out.println();
        }
        sc.close();

    } 
}
