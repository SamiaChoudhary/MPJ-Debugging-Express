package mpjtest;
package mpjtest;

import mpi.*;

public class PingPongDemo {

    public static void main(String[] args) throws Exception {
        // 1. Initialize MPI execution environment
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        // Ensure exactly 2 processes are running
        if (size != 2) {
            if (rank == 0) {
                System.out.println("Error: PingPongDemo requires exactly 2 processes (np = 2).");
            }
            MPI.Finalize();
            return;
        }

        int[] counter = new int[1]; // Buffer holding the ping-pong counter
        counter[0] = 0;
        final int LIMIT = 10;
        final int TAG = 0;

        // 2. Iterative point-to-point Ping-Pong loop until counter reaches 10
        while (counter[0] < LIMIT) {
            if (rank == 0) {
                // Process 0 sends the current counter to Process 1
                System.out.println("Process 0 sending counter = " + counter[0] + " to Process 1");
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 1, TAG);

                // Process 0 waits to receive the incremented counter back from Process 1
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 1, TAG);
                System.out.println("Process 0 received counter = " + counter[0] + " from Process 1");
            } else if (rank == 1) {
                // Process 1 receives the counter from Process 0
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 0, TAG);

                // Increment counter by 1 and send it back to Process 0
                counter[0]++;
                System.out.println("Process 1 incremented counter to " + counter[0] + " and sending back to Process 0");
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 0, TAG);
            }
        }

        if (rank == 0) {
            System.out.println("Ping-Pong completed cleanly! Final counter = " + counter[0]);
        }

        // 3. Cleanly terminate MPI environment
        MPI.Finalize();
    }
}