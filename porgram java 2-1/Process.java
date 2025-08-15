import java.util.*;

class Process {
    int pid; 
    int bt;
    int priority;

    Process(int pid, int bt, int priority) {
        this.pid = pid;
        this.bt = bt;
        this.priority = priority;
    }

    public int prior() {
        return priority;
    }
}

class PriorityScheduling {
    public void findWaitingTime(Process proc[], int n, int wt[]) {
        // Initialize waiting time for the first process
        wt[0] = 0; 

        // Calculate waiting time for each process
        for (int i = 1; i < n; i++) {
            wt[i] = proc[i - 1].bt + wt[i - 1]; // Waiting time accumulates the burst time of the previous process
        }
    }

    public void findTurnAroundTime(Process proc[], int n, int wt[], int tat[]) {
        for (int i = 0; i < n; i++) {
            tat[i] = proc[i].bt + wt[i]; // Turnaround time = burst time + waiting time
        }
    }

    public void findAvgTime(Process proc[], int n) {
        int wt[] = new int[n], tat[] = new int[n];
        int total_wt = 0, total_tat = 0;

        findWaitingTime(proc, n, wt);
        findTurnAroundTime(proc, n, wt, tat);

        System.out.println("\nProcesses   Burst time   Waiting time   Turn around time");
        for (int i = 0; i < n; i++) {
            total_wt += wt[i];
            total_tat += tat[i];
            System.out.printf(" %d\t\t%d\t\t%d\t\t%d\n", proc[i].pid, proc[i].bt, wt[i], tat[i]);
        }
        System.out.printf("\nAverage waiting time = %.2f", (float) total_wt / n);
        System.out.printf("\nAverage turn around time = %.2f\n", (float) total_tat / n);
    }

    public void priorityScheduling(Process proc[], int n) {
        // Sort the processes by priority (higher value = higher priority)
        Arrays.sort(proc, new Comparator<Process>() {
            @Override
            public int compare(Process a, Process b) {
                return b.prior() - a.prior(); 
            }
        });

        System.out.print("Order in which processes get executed: ");
        for (int i = 0; i < n; i++) {
            System.out.print(proc[i].pid + " ");
        }
        System.out.println();

        findAvgTime(proc, n);
    }

    public static void main(String[] args) {
        PriorityScheduling ob = new PriorityScheduling();
        int n = 3;
        Process proc[] = new Process[n];
        proc[0] = new Process(1, 10, 2);
        proc[1] = new Process(2, 5, 0);
        proc[2] = new Process(3, 8, 1);
        ob.priorityScheduling(proc, n);
    }
}
