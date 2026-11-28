package mpjtest;
import mpi.*;
public class PingPongDemo {

    public static void main(String[] args) throws Exception {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        
    }
}
