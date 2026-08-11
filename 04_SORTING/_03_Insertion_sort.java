public class _03_Insertion_sort {
    static void insertion(int arr[], int n) {
        for (int i = 1; i <= n-1; i++) {
            int j = i;
            while (j > 0 && arr[j - 1] > arr[j]) {
                int temp = arr[j - 1];
                arr[j - 1] = arr[j];
                arr[j] = temp;
                j--;
            }
        }
       
    }
    public static void main(String[] args) {
        int arr[] = { 75, 50, 2, 8, 5, 6 };
        System.out.print("Sorted array : ");
        insertion(arr, 6);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
