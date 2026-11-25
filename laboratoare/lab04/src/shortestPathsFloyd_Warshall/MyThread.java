package shortestPathsFloyd_Warshall;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class MyThread extends Thread{
    private int id;
    private int[][] graph;
    private int P;
    CyclicBarrier barrier;

    public MyThread(int id, int[][] graph, int P, CyclicBarrier barrier) {
        this.id = id;
        this.graph = graph;
        this.P = P;
        this.barrier = barrier;
    }

    public void run() {
        // Parallelize me (You might want to keep the original code in order to compare)
        double startDouble = id * (double) 5 / P;
        double endDouble = Math.min((id + 1) * (double) 5 / P, 5);

        int start = (int) startDouble;
        int end = (int) endDouble;

        // for (int k = start; k < end; k++) { nu este corect sa impart k pt ca rez. curent depinde de rez. anterior
        for (int k = 0; k < 5; k++) {
            try {
                barrier.await();
                for (int i = start; i < end; i++) {
                        for (int j = 0; j < 5; j++) {
                            graph[i][j] = Math.min(graph[i][k] + graph[k][j], graph[i][j]);
                        }
                }
            } catch (BrokenBarrierException | InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
