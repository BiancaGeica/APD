public class Main {
    public static void main(String args[]) {
        int NUMBER_OF_THREADS = 4;
        Thread[] t = new Thread[NUMBER_OF_THREADS];

        for (int i = 0; i < NUMBER_OF_THREADS; i++) {
            t[i] = new MyThread(i);
            t[i].start();
        }

        for (int i = 0; i < NUMBER_OF_THREADS; i++) {
            try {
                t[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
