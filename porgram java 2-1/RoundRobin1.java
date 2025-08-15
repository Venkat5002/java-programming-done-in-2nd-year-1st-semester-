public class RoundRobin1 {
    static void roundRobin(int processes[], int bt[], int quantum) {
        int n = processes.length, t = 0, totalWT = 0, totalTAT = 0;
        int[] rem_bt = bt.clone(), wt = new int[n], tat = new int[n];

        while (true) {
            boolean done = true;
            for (int i = 0; i < n; i++) {
                if (rem_bt[i] > 0) {
                    done = false;
                    if (rem_bt[i] > quantum) {
                        t += quantum;
                        rem_bt[i] -= quantum;
                    } else {
                        t += rem_bt[i];
                        wt[i] = t - bt[i];
                        rem_bt[i] = 0;
                    }
                }
            }
            if (done) break;
        }

        for (int i = 0; i < n; i++) {
            tat[i] = bt[i] + wt[i];
            totalWT += wt[i];
            totalTAT += tat[i];
        }

        System.out.println("PN  B  WT  TAT");
        for (int i = 0; i < n; i++)
            System.out.printf("%2d %3d %3d %4d\n", processes[i], bt[i], wt[i], tat[i]);

        System.out.printf("\nAvg WT: %.2f\nAvg TAT: %.2f\n", 
                          (float) totalWT / n, (float) totalTAT / n);
    }

    public static void main(String[] args) {
        int[] processes = {1, 2, 3}, bt = {10, 5, 8};
        int quantum = 2;
        roundRobin(processes, bt, quantum);
    }
}
