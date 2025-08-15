import java.util.Scanner;

public class SJF3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] process = new int[n], bt = new int[n], wt = new int[n], tat = new int[n];
        float totalWT = 0, totalTAT = 0;

        // Input burst times
        System.out.println("Enter Burst Times:");
        for (int i = 0; i < n; i++) {
            System.out.printf("Process[%d]: ", i + 1);
            process[i] = i + 1;
            bt[i] = sc.nextInt();
        }

        // Sort processes by burst time
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (bt[j] < bt[i]) {
                    int temp = bt[i];
                    bt[i] = bt[j];
                    bt[j] = temp;
                    temp = process[i];
                    process[i] = process[j];
                    process[j] = temp;
                }
            }
        }

        // Calculate waiting time and turnaround time
        for (int i = 1; i < n; i++) wt[i] = wt[i - 1] + bt[i - 1];
        for (int i = 0; i < n; i++) {
            tat[i] = bt[i] + wt[i];
            totalWT += wt[i];
            totalTAT += tat[i];
        }

        // Print process details
        System.out.println("\nPN  BT  WT  TAT");
        for (int i = 0; i < n; i++) 
            System.out.printf("P%d %3d %3d %4d\n", process[i], bt[i], wt[i], tat[i]);

        // Print averages
        System.out.printf("\nAvg WT: %.2f\nAvg TAT: %.2f\n", totalWT / n, totalTAT / n);
    }
}
