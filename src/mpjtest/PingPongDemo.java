package mpjtest;
import mpi.*;
public class PingPongDemo {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int Size = MPI.COMM_WORLD.Size();

   
        if (Size != 2) {
            if (rank == 0) {
                System.out.println("Error: PingPongDemo requires exactly 2 processes (np = 2).");
            }
            MPI.Finalize();
            return;
        }
        int[] counter = new int[1];
        counter[0] = 0;
        final int LIMIT = 10;
        final int TAG = 0;
        while (counter[0] < LIMIT) {
            if (rank == 0) {
                System.out.println("Process 0 sending counter = " + counter[0] + " to Process 1");
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 1, TAG);
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 1, TAG);
                System.out.println("Process 0 received counter = " + counter[0] + " from Process 1");
            } else if (rank == 1) {
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 0, TAG);
                counter[0]++;
                System.out.println("Process 1 incremented counter to " + counter[0] + " and sending back to Process 0");
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 0, TAG);
            }
        }
        if (rank == 0) {
            System.out.println("Ping-Pong completed cleanly! Final counter = " + counter[0]);
        }
        MPI.Finalize();
    }
}
