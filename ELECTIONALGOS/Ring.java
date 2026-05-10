import java.util.Scanner;
import java.util.ArrayList;

class Ring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] processes = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            processes[i] = 1; // active
        }
        //Print logical ring order
        System.out.println("Logical Ring : ");
        
        for(int i=1;i <= n;i++) {
        	  System.out.print("P"+i+"->");
        }
        System.out.println("P1");
        
        
        System.out.println("Initial Coordinator is P" + n);

        System.out.print("Enter process to crash: ");
        int crash = sc.nextInt();
        processes[crash] = 0;

        System.out.println("P" + crash + " crashed.");
        
        // New logical ring order
        for(int i = 1; i<=n;i++) {
        	if(processes[i] == 1) {
        		 System.out.print("P"+i+"->");
        	}
        	else {
        		System.out.print("X->");
        	}
        }
        System.out.println("P1");
        
        
        System.out.print("Enter process which starts election: ");
        int initiator = sc.nextInt();

        ArrayList<Integer> electionList = new ArrayList<>();

        System.out.println("\nElection message passing:");

        int current = initiator;

        do {
            if (processes[current] == 1) {
                electionList.add(current);
                System.out.println("P" + current + " adds its ID to election message");
            }

            current = (current % n) + 1; // move to next process

        } while (current != initiator);

        int coordinator = -1;

        for (int id : electionList) {
            if (id > coordinator) {
                coordinator = id;
            }
        }

        System.out.println("\nElection completed.");
        System.out.println("New Coordinator is P" + coordinator);

        

        sc.close();
    }
}
