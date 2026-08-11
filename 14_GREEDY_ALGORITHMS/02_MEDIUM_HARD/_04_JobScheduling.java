// Job Sequencing with Deadline 
// Tumhe N jobs diye gaye hain. Har job ke saath 3 cheezein di hoti hain:
// Job ID
// Deadline (kitne time tak job complete karni hai)
// Profit (agar job deadline ke andar complete ho jaye to milne wala profit)
// Har job ko complete karne mein 1 unit time lagta hai.
// Tum ek time par sirf ek hi job kar sakte ho. Agar koi job uski deadline se pehle ya usi time par complete ho jati hai, tabhi uska profit milega.
// Tumhara task hai:
// Maximum number of jobs schedule karna
// Total profit ko maximum banana


import java.util.*;
class Job {
    int id;
    int deadline;
    int profit;

    Job(int id, int deadline, int profit) {
        this.id = id;
        this.deadline = deadline;
        this.profit = profit;
    }
}

public class _04_JobScheduling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of jobs: ");
        int n = sc.nextInt();
        Job[] jobs = new Job[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter Job ID, Deadline and Profit:");
            int id = sc.nextInt();
            int deadline = sc.nextInt();
            int profit = sc.nextInt();
            jobs[i] = new Job(id, deadline, profit);
        }

        // Sort jobs by profit (descending)
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

        // Find maximum deadline
        int maxDeadline = 0;
        for (int i = 0; i < n; i++) {
            if (jobs[i].deadline > maxDeadline) {
                maxDeadline = jobs[i].deadline;
            }
        }

        int[] slot = new int[maxDeadline + 1];
        Arrays.fill(slot, -1);

        int count = 0;
        int totalProfit = 0;

        // Scheduling jobs
        for (int i = 0; i < n; i++) {
            for (int j = jobs[i].deadline; j > 0; j--) {
                if (slot[j] == -1) {
                    slot[j] = jobs[i].id;
                    count++;
                    totalProfit += jobs[i].profit;
                    break;
                }
            }
        }

        System.out.println("Number of jobs done: " + count);
        System.out.println("Total profit: " + totalProfit);
        sc.close();
    }
}