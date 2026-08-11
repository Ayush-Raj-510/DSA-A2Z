public class _04_Merge_sort {
    static void mergeing(int arr[], int low, int mid, int high) {
        int temp[] = new int[high - low + 1];  // temp size = high - low + 1
        int left = low;
        int right = mid + 1;
        int k = 0; // index for temp[]
    // Merge two sorted parts
        while (left <= mid && right <= high) {
            if (arr[left] < arr[right]) {
                temp[k++] = arr[left++];
            } 
            else {
                temp[k++] = arr[right++];
            }
        }
        // Copy remaining elements of left part (if any)
        while (left <= mid) {
            temp[k++] = arr[left++];
        }
        // Copy remaining elements of right part (if any)
        while (right <= high) {
            temp[k++] = arr[right++];
        }
        // Copy temp back to original array
        for (int i = 0; i < temp.length; i++) {
            arr[low + i] = temp[i];
        }
    }
    static void merge(int arr[], int low,int high) {
        if (low == high) {
            return;
        }
        int mid = (low + high) / 2;
        merge(arr, low, mid);
        merge(arr, mid + 1, high);
        mergeing(arr, low, mid, high);
       
    }
    public static void main(String[] args) {
        int arr[] = { 75, 50, 10, 8, 5, 6 };
        System.out.print("Sorted array : ");
        merge(arr, 0,5);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
