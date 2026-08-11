import java.util.Scanner;
import java.util.Arrays;

class Item {
    int value, weight;

    Item(int v, int w) {
        value = v;
        weight = w;
    }
}
public class _02_Fractional_knapsack {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        System.out.print("Enter knapsack capacity: ");
        int W = sc.nextInt();
        Item arr[] = new Item[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value and weight of item " + (i + 1) + ": ");
            int value = sc.nextInt();
            int weight = sc.nextInt();
            arr[i] = new Item(value, weight);
        }
        // sort by value/weight ratio (descending)
        Arrays.sort(arr, (a, b) -> {
            double r1 = (double) a.value / a.weight;
            double r2 = (double) b.value / b.weight;
            return Double.compare(r2, r1);
        });
        double maxValue = 0;
        for (int i = 0; i < n; i++) {
            int weight = arr[i].weight;
            int value = arr[i].value;
            if (weight <= W) { // take full item
                W = W - weight;
                maxValue = maxValue + value;
            } else { // take fractional part
                double ratio = (double) value / weight;
                maxValue = maxValue + ratio * W;
                break;
            }
        }
        System.out.println("Maximum value = " + maxValue);
        sc.close();
    }
    
}