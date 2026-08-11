import java.util.*;

class _07_Insert_Interval {

    public static int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList<>();
        int i = 0;
        int n = intervals.length;

        // Add intervals before newInterval
        while (i < n && intervals[i][1] < newInterval[0]) {
            res.add(intervals[i]);
            i++;
        }

        // Merge overlapping intervals
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }

        res.add(newInterval);

        // Add remaining intervals
        while (i < n) {
            res.add(intervals[i]);
            i++;
        }

        return res.toArray(new int[res.size()][]);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of intervals : ");
        int n = sc.nextInt(); // number of intervals
        int[][] intervals = new int[n][2];

        for(int i = 0; i < n; i++){
            intervals[i][0] = sc.nextInt();
            intervals[i][1] = sc.nextInt();
        }

        int[] newInterval = new int[2];
        System.out.print("Enter new interval : ");
        newInterval[0] = sc.nextInt();
        newInterval[1] = sc.nextInt();

        int[][] result = insert(intervals, newInterval);

        for(int i = 0; i < result.length; i++){
            System.out.println(result[i][0] + " " + result[i][1]);
        }

        sc.close();
    }
}

