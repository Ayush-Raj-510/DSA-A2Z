import java.util.Scanner;
import java.util.Arrays;

public class _01_N_Meetings {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of meetings: ");
        int n = sc.nextInt();
        int start[] = new int[n];
        int end[] = new int[n];
        System.out.println("Enter start times:");
        for(int i = 0; i < n; i++){
            start[i] = sc.nextInt();
        }
        System.out.println("Enter end times:");
        for(int i = 0; i < n; i++){
            end[i] = sc.nextInt();
        }
        Integer index[] = new Integer[n];
        for(int i = 0; i < n; i++){
            index[i] = i;
        }
        // sort meetings by end time
        Arrays.sort(index, (a, b) -> end[a] - end[b]);
        int lastEnd = -1;
        int count = 0;
        System.out.print("Meetings that can be performed:");
        for (int i = 0; i < n; i++) {
            int i1 = index[i];
            if (start[i1] > lastEnd) {
                System.out.print((i1 + 1) + " ");
                lastEnd = end[i1];
                count++;
            }
        }
        System.out.println();
        System.out.println("Maximum number of meetings : " + count);
        sc.close();
    }
}