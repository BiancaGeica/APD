package ex6;

import java.util.concurrent.ForkJoinPool;

public class Main {
    public static int N = 4;

    public static void main(String[] args) {
        int[] graph = new int[N];

        ForkJoinPool fjp = new ForkJoinPool(4);
        fjp.invoke(new Task(graph, 0)); // 0 = step
        fjp.shutdown();
        // queens(graph, 0);
    }
}
