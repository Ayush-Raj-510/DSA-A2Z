import java.util.Scanner;

public class _09_SpiralTraversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("NOTE : Enter rows and cols must be equal ");
        System.out.print("Enter rows of the matrix : ");
        int r = sc.nextInt();
        System.out.print("Enter cols of the matrix : ");
        int c = sc.nextInt();
        int mat[][] = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print("Enter element at index [" + i + "][" + j + "]: ");
                mat[i][j] = sc.nextInt();
            }
        }
        System.out.println("Matrix/array you given : ");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.printf("%4d", mat[i][j]);
            }
            System.out.println();
        }
        int top = 0, bottom = r - 1;
        int left = 0, right = c - 1;
        System.out.print("Spiral Traversal: ");
        while (top <= bottom && left <= right) {
            // top row
            for (int i = left; i <= right; i++) {
                System.out.print(mat[top][i] + " ");
            }
            top++;
            // right column
            for (int i = top; i <= bottom; i++) {
                System.out.print(mat[i][right] + " ");
            }
            right--;
            // bottom row
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.print(mat[bottom][i] + " ");
                }
                bottom--;
            }
            // left column
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(mat[i][left] + " ");
                }
                left++;
            }
        }
        sc.close();
    }
}
