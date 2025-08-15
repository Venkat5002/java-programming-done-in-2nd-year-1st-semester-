
import java.util.Scanner;
public class SJF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] process = new int[n];
        int[] burstTime = new int[n];
        int[] waitingTime = new int[n];
        int[] turnAroundTime = new int[n];
        int totalWaitingTime = 0, totalTurnAroundTime = 0;

        System.out.println("\nEnter Burst time:");
        for (int i = 0; i < n; i++) {
            System.out.print("Process[" + (i + 1) + "]: ");
            burstTime[i] = sc.nextInt();
            process[i] = i + 1; // Process ID
        }

        for (int i = 0; i < n; i++) {
            int pos = i;
            for (int j = i + 1; j < n; j++) {
                if (burstTime[j] < burstTime[pos]) {
                    pos = j;
                }
            }
            int temp = burstTime[i];
            burstTime[i] = burstTime[pos];
            burstTime[pos] = temp;
            temp = process[i];
            process[i] = process[pos];
            process[pos] = temp;
        }
        waitingTime[0] = 0; // Waiting time for the first process
        for (int i = 1; i < n; i++) {
            waitingTime[i] = 0;
            for (int j = 0; j < i; j++) {
                waitingTime[i] += burstTime[j];
            }
            totalWaitingTime += waitingTime[i];
        }

        System.out.println("\nProcess\tBurst Time\tWaiting Time\tTurnaround Time");
        for (int i = 0; i < n; i++) {
            turnAroundTime[i] = burstTime[i] + waitingTime[i]; // Turnaround Time = Burst Time + Waiting Time
            totalTurnAroundTime += turnAroundTime[i];
            System.out.printf("p%d\t\t%d\t\t%d\t\t%d\n", process[i], burstTime[i], waitingTime[i], turnAroundTime[i]);
        }

        float avgWaitingTime = (float) totalWaitingTime / n;
        float avgTurnAroundTime = (float) totalTurnAroundTime / n;

        System.out.printf("\nAverage Waiting Time: %.2f", avgWaitingTime);
        System.out.printf("\nAverage Turnaround Time: %.2f\n", avgTurnAroundTime);

        sc.close();
    }
}
