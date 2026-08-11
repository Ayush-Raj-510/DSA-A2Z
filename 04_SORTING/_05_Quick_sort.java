public class _05_Quick_sort {
    static int partiton(int arr[], int low, int high) {
        int pivot = arr[low];
        int i = low;
        int j = high;
        while (i < j) {
            while (arr[i] <= pivot && i <= high - 1) {
                i++;
            }
            while (arr[j] > pivot && j >= low + 1) {
                j--;
            }
            if (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;
        return j;
        
    }
    static void quick(int arr[], int low, int high) {
        if (low<high) {
            int pIndex = partiton(arr, low, high);
            quick(arr, low, pIndex - 1);
            quick(arr, pIndex + 1, high);
        }
    }
    public static void main(String[] args) {
        int arr[] = { 75, 2, 10, 113, 5, 6 };
        System.out.print("Sorted array : ");
        quick(arr, 0,5);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
