package ex3;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

public class MyRunnable implements Runnable{
    private int[] graph;
    private int step;
    private AtomicInteger inQueue;
    private ExecutorService tpe;

    public MyRunnable(int[] graph, int step, AtomicInteger inQueue, ExecutorService tpe) {
        this.graph = graph;
        this.step = step;
        this.inQueue = inQueue;
        this.tpe = tpe;
    }

    @Override
    public void run() {
        if (Main.N == step) {
            printQueens(graph);
        } else {
            for (int i = 0; i < Main.N; ++i) {
                int[] newGraph = graph.clone();
                newGraph[step] = i;

                if (check(newGraph, step)) {
                    inQueue.incrementAndGet();
                    tpe.submit(new ex3.MyRunnable(newGraph, step + 1, inQueue, tpe));
                }
            }
        }

        int left = inQueue.decrementAndGet();
        if (left == 0) {
            tpe.shutdown();
        }
    }

    private static void printQueens(int[] sol) {
        StringBuilder aux = new StringBuilder();
        for (int i = 0; i < sol.length; i++) {
            aux.append("(").append(sol[i] + 1).append(", ").append(i + 1).append("), ");
        }
        aux = new StringBuilder(aux.substring(0, aux.length() - 2));
        System.out.println("[" + aux + "]");
    }

    private static boolean check(int[] arr, int step) {
        for (int i = 0; i <= step; i++) {
            for (int j = i + 1; j <= step; j++) {
                if (arr[i] == arr[j] || arr[i] + i == arr[j] + j || arr[i] + j == arr[j] + i)
                    return false;
            }
        }
        return true;
    }
}
