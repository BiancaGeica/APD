package oneProducerOneConsumer;

public class Buffer {
    private int a = -1; // datele care pot fi puse in buffer

    void put(int value) {
        synchronized (this) {
            if (a != -1) {
                try {
                    this.wait();
                } catch (InterruptedException e) {
                    //print
                }
            }
        }

        a = value;
    }

    int get() {
        return a;
    }
}
