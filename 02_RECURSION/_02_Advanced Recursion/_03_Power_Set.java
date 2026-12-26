import java.util.*;

public class _03_Power_Set {
    public static void createsubset(int index, int arr[], List<Integer> currentNumber, List<List<Integer>> ans) {
        if (index == arr.length) {
            ans.add(new ArrayList<>(currentNumber));
            return;
        }
        currentNumber.add(arr[index]);
        createsubset(index + 1, arr, currentNumber, ans);
        currentNumber.remove(currentNumber.size() - 1);
        createsubset(index + 1, arr, currentNumber, ans);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + i + " index : ");
            arr[i] = sc.nextInt();
        }
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> currentNumber = new ArrayList<>();
        createsubset(0, arr, currentNumber, ans);
        System.out.print("All Subsets : ");
        for (List<Integer> subset : ans) {
            System.out.print(subset + ", ");    
        }
        sc.close();
    }
}
