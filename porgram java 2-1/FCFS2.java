public class FCFS2 {
    static void fcfs(int processes[], int bt[]) {
        int n = processes.length, totalWT = 0, totalTAT = 0;
        int[] wt = new int[n], tat = new int[n];
        
        // Calculate waiting time
        for (int i = 1; i < n; i++) 
            wt[i] = bt[i - 1] + wt[i - 1];
        
        // Calculate turnaround time and print details
        System.out.println("PN  B  WT  TAT");
        for (int i = 0; i < n; i++) {
            tat[i] = bt[i] + wt[i];
            totalWT += wt[i];
            totalTAT += tat[i];
            System.out.printf("%2d %3d %3d %4d\n", processes[i], bt[i], wt[i], tat[i]);
        }

        System.out.printf("\nAvg WT: %.2f\nAvg TAT: %.2f\n", 
                          (float) totalWT / n, (float) totalTAT / n);
    }

    public static void main(String[] args) {
        int[] processes = {1, 2, 3}, burst_time = {10, 5, 8};
        fcfs(processes, burst_time);
    }
}
