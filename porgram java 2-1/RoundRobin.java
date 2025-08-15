public class RoundRobin {
    static void findWaitingTime(int processes[], int n, int bt[], int wt[], int quantum) {
        int rem_bt[] = new int[n];
        for (int i = 0; i < n; i++) {
            rem_bt[i] = bt[i];
        }
        int t = 0;
        while (true) {
            boolean done = true;
            for (int i = 0; i < n; i++) {
                if (rem_bt[i] > 0) {
                    done = false; // There is a pending process
                    if (rem_bt[i] > quantum) {
                        t += quantum;
                        rem_bt[i] -= quantum;
                    } else { // Last cycle for this process
                        t += rem_bt[i];
                        wt[i] = t - bt[i];
                        rem_bt[i] = 0;
                    }
                }
            }
            if (done) {
                break;
            }
        }
    }

static void findTurnAroundTime(int processes[], int n, int bt[], int wt[], int tat[]) {
        for (int i = 0; i < n; i++) {
            tat[i] = bt[i] + wt[i];
        }
    }

    static void findAvgTime(int processes[], int n, int bt[], int quantum) {
        int wt[] = new int[n], tat[] = new int[n];
        int total_wt = 0, total_tat = 0;
        
        findWaitingTime(processes, n, bt, wt, quantum);
        findTurnAroundTime(processes, n, bt, wt, tat);
        System.out.println("PN  B  WT  TAT");
        for (int i = 0; i < n; i++) {
            total_wt += wt[i];
            total_tat += tat[i];
            System.out.printf(" %d  %d  %d  %d\n", processes[i], bt[i], wt[i], tat[i]);
        }
        
        System.out.printf("Average waiting time = %.2f\n", (float) total_wt / n);
        System.out.printf("Average turn around time = %.2f\n", (float) total_tat / n);
    }

    public static void main(String[] args) {
        int processes[] = {1, 2, 3};
        int n = processes.length;
        int burst_time[] = {10, 5, 8};
        int quantum = 2;
        findAvgTime(processes, n, burst_time, quantum);
    }
}
