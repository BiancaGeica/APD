package ex3.doubleVectorElementsParallel;

public class MyThread extends Thread{
    private int id;
    private int N;
    private int P;
    private int[] v;

    public MyThread(int id, int N, int P, int[] v) {
        this.id = id;
        this.N = N;
        this.P = P;
        this.v = v;
    }

    public void run() {
        double startDouble = id * (double) N / P;
        double endDouble = Math.min((id + 1) * (double) N / P, N);

        int start = (int) startDouble;
        int end = (int) endDouble;

        for (int i = start; i < end; i++) {
            v[i] = v[i] * 2;
        }
    }
}
