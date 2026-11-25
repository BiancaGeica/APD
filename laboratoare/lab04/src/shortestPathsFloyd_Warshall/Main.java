package shortestPathsFloyd_Warshall;

import java.util.concurrent.CyclicBarrier;

public class Main {

    public static void main(String[] args) {
        int M = 9;
        int P = 4;
        int[][] graph = {{0, 1, M, M, M},
                {1, 0, 1, M, M},
                {M, 1, 0, 1, 1},
                {M, M, 1, 0, M},
                {M, M, 1, M, 0}};

        CyclicBarrier barrier = new CyclicBarrier(P);

        Thread[] t = new Thread[P];

        for (int i = 0; i < P; i++) {
            t[i] = new MyThread(i, graph, P, barrier);
            t[i].start();
        }

        for (int i = 0; i < P; i++) {
            try {
                t[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

//        // Parallelize me (You might want to keep the original code in order to compare)
//        for (int k = 0; k < 5; k++) {
//            for (int i = 0; i < 5; i++) {
//                for (int j = 0; j < 5; j++) {
//                    graph[i][j] = Math.min(graph[i][k] + graph[k][j], graph[i][j]);
//                }
//            }
//        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(graph[i][j] + " ");
            }
            System.out.println();
        }
    }
}
