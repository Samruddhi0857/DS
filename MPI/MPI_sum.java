import mpi.*;

public class MPI_Sum {
    public static void main(String[] args) throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int[] array = {1,2,3,4,5,6,7,8};
        int n = array.length / size;

        int[] local = new int[n];

        // Distribute array chunks
        MPI.COMM_WORLD.Scatter(array, 0, n, MPI.INT,
                               local, 0, n, MPI.INT, 0);

        int localSum = 0;
        for (int i : local) localSum += i;

        System.out.println("Process " + rank + " sum: " + localSum);

        int[] total = new int[1];

        // Collect and sum at root
        MPI.COMM_WORLD.Reduce(new int[]{localSum}, 0,
                             total, 0, 1,
                             MPI.INT, MPI.SUM, 0);

        if (rank == 0)
            System.out.println("Final Sum = " + total[0]);

        MPI.Finalize();
    }
}


