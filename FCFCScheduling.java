import java.util.Scanner;

public class FCFCScheduling {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Number of processes must be positive.");
            scanner.close();
            return;
        }

        int[] burstTime = new int[n];
        int[] waitingTime = new int[n];
        int[] turnaroundTime = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter burst time for P" + (i + 1) + ": ");
            burstTime[i] = scanner.nextInt();
            if (burstTime[i] < 0) {
                System.out.println("Burst time cannot be negative.");
                scanner.close();
                return;
            }
        }

        waitingTime[0] = 0;
        for (int i = 1; i < n; i++) {
            waitingTime[i] = waitingTime[i - 1] + burstTime[i - 1];
        }

        int totalWaiting = 0;
        int totalTurnaround = 0;

        System.out.println("\nProcess\tBurst Time\tWaiting Time\tTurnaround Time");
        for (int i = 0; i < n; i++) {
            turnaroundTime[i] = waitingTime[i] + burstTime[i];
            totalWaiting += waitingTime[i];
            totalTurnaround += turnaroundTime[i];

            System.out.println("P" + (i + 1) + "\t" + burstTime[i] + "\t\t"
                    + waitingTime[i] + "\t\t" + turnaroundTime[i]);
        }

        System.out.printf("\nAverage Waiting Time: %.2f%n", (double) totalWaiting / n);
        System.out.printf("Average Turnaround Time: %.2f%n", (double) totalTurnaround / n);

        scanner.close();
    }
}
