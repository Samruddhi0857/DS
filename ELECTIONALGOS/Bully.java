import java.util.Scanner;

class Bully {

    static int[] processes;
    static int n;

    static void election(int initiator) {
        boolean higherFound = false;

        for (int i = initiator + 1; i <= n; i++) {
            System.out.println("P" + initiator + " sends ELECTION to P" + i);

            if (processes[i] == 1) {
                System.out.println("P" + i + " responds OK to P" + initiator);
                higherFound = true;
            }
        }

        for (int i = initiator + 1; i <= n; i++) {
            if (processes[i] == 1) {
                System.out.println("\nP" + i + " starts its own election");
                election(i);
                return;
            }
        }

        if (!higherFound) {
            System.out.println("\nP" + initiator + " becomes new COORDINATOR");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        n = sc.nextInt();

        processes = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            processes[i] = 1;
        }

        System.out.println("Initial Coordinator is P" + n);

        System.out.print("Enter process to crash: ");
        int crash = sc.nextInt();
        processes[crash] = 0;

        System.out.println("P" + crash + " crashed.");

        System.out.print("Enter initiator process: ");
        int initiator = sc.nextInt();

        System.out.println("\nElection begins:\n");
        election(initiator);

        sc.close();
    }
}

