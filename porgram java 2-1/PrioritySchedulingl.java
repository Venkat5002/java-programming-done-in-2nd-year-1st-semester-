import java.util.*;

class Process {
    int pid, bt, priority;

    Process(int pid, int bt, int priority) {
        this.pid = pid;
        this.bt = bt;
        this.priority = priority;
    }
}

public class PrioritySchedulingl {
    public static void main(String[] args) {
        Process[] proc = {
            new Process(1, 10, 2),
            new Process(2, 5, 0),
            new Process(3, 8, 1)
        };

        Arrays.sort(proc, (a, b) -> b.priority - a.priority); // Sort by priority

        int n = proc.length, totalWT = 0, totalTAT = 0, wt = 0;
        System.out.println("Processes Burst Waiting Turnaround");

        for (int i = 0; i < n; i++) {
            int tat = wt + proc[i].bt; // Turnaround time
            totalWT += wt;
            totalTAT += tat;

            System.out.printf("%8d %5d %7d %10d\n", proc[i].pid, proc[i].bt, wt, tat);
            wt += proc[i].bt; // Waiting time for next process
        }

        System.out.printf("\nAvg Waiting Time: %.2f", (float) totalWT / n);
        System.out.printf("\nAvg Turnaround Time: %.2f\n", (float) totalTAT / n);
    }
}
