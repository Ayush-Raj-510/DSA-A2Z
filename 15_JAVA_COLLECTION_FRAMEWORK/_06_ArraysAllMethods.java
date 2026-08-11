import java.util.Arrays;

public class _06_ArraysAllMethods {
    public static void main(String[] args) {

        // Original array
        int arr[] = {5, 2, 8, 1, 9};

        // 1. toString() -> print array
        System.out.println("Original Array: " + Arrays.toString(arr));

        // 2. sort()
        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        // 3. binarySearch()
        int index = Arrays.binarySearch(arr, 8);
        System.out.println("Index of 8: " + index);

        // 4. fill()
        int fillArr[] = new int[5];
        Arrays.fill(fillArr, 7);
        System.out.println("Filled Array: " + Arrays.toString(fillArr));

        // 5. copyOf()
        int copyArr[] = Arrays.copyOf(arr, 7);
        System.out.println("Copy Of Array: " + Arrays.toString(copyArr));

        // 6. copyOfRange()
        int rangeArr[] = Arrays.copyOfRange(arr, 1, 4);
        System.out.println("Copy Of Range: " + Arrays.toString(rangeArr));

        // 7. equals()
        int arr2[] = {1, 2, 5, 8, 9};
        System.out.println("Arrays Equal: " + Arrays.equals(arr, arr2));

        // 8. compare()
        System.out.println("Compare Arrays: " + Arrays.compare(arr, arr2));

        // 9. mismatch()
        int arr3[] = {1, 2, 5, 10, 9};
        System.out.println("Mismatch Index: " + Arrays.mismatch(arr2, arr3));

        // 10. parallelSort()
        int arr4[] = {9, 4, 7, 3, 6};
        Arrays.parallelSort(arr4);
        System.out.println("Parallel Sorted: " + Arrays.toString(arr4));

        // 11. deepToString() (for 2D arrays)
        int matrix[][] = {{1,2},{3,4}};
        System.out.println("2D Array: " + Arrays.deepToString(matrix));

        // 12. deepEquals()
        int matrix2[][] = {{1,2},{3,4}};
        System.out.println("2D Arrays Equal: " + Arrays.deepEquals(matrix, matrix2));
    }
}