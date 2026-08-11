public class _02_Bubble_sort {
    static void bubble(int arr[], int n) {
        for (int i = n - 1 ; i >= 0; i--) {
            for (int j = 0; j <= i-1; j++) {
                if (arr[j]>arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
       
    }
    public static void main(String[] args) {
        int arr[] = { 75, 50, 82, 8, 5, 6 };
        System.out.print("Sorted array : ");
        bubble(arr, 6);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
