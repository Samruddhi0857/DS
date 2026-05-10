import mpi.*;

public class BerkeleyMPI {

    public static void main(String[] args) throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        // Each process has its own clock (example values)
        int localTime = 10 + rank * 2;  
        // P0=10, P1=12, P2=14, P3=16...

        System.out.println("Process " + rank + " initial time: " + localTime);

        int[] times = new int[size];

        // Gather all times at root
        MPI.COMM_WORLD.Gather(new int[]{localTime}, 0, 1, MPI.INT,
                              times, 0, 1, MPI.INT, 0);

        int avg = 0;

        if (rank == 0) {
            int sum = 0;

            for (int i = 0; i < size; i++) {
                sum += times[i];
            }

            avg = sum / size;

            System.out.println("Average time: " + avg);
        }

        // Broadcast average to all
        int[] avgArr = new int[1];
        if (rank == 0) avgArr[0] = avg;

        MPI.COMM_WORLD.Bcast(avgArr, 0, 1, MPI.INT, 0);
        avg = avgArr[0];

        // Adjust local clocks
        int adjustedTime = localTime + (avg - localTime);

        System.out.println("Process " + rank + " adjusted time: " + adjustedTime);

        MPI.Finalize();
    }
}

