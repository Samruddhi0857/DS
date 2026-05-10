import mpi.*;
import java.util.Scanner;

public class MPI_backup {

    public static void main(String[] args) throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int[] n = new int[1];   // array because MPI uses buffers

        // Only process 0 takes input
        if(rank == 0) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter number of elements: ");
            n[0] = sc.nextInt();
        }

        // Send n to all processes
        MPI.COMM_WORLD.Bcast(n, 0, 1, MPI.INT, 0);

        int[] array = new int[n[0]];

        // Only root takes array input
        if(rank == 0) {

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter array elements:");

            for(int i=0; i<n[0]; i++) {
                array[i] = sc.nextInt();
            }
        }

        int chunk = n[0] / size;

        int[] local = new int[chunk];

        // Distribute array
        MPI.COMM_WORLD.Scatter(array, 0, chunk, MPI.INT,
                               local, 0, chunk, MPI.INT, 0);

        int localSum = 0;

        for(int i : local)
            localSum += i;

        System.out.println("Process " + rank +
                           " local sum = " + localSum);

        int[] total = new int[1];

        // Add all local sums
        MPI.COMM_WORLD.Reduce(
                new int[]{localSum}, 0,
                total, 0,
                1,
                MPI.INT,
                MPI.SUM,
                0);

        // Root prints final answer
        if(rank == 0) {
            System.out.println("Final Sum = " + total[0]);
        }

        MPI.Finalize();
    }
}
