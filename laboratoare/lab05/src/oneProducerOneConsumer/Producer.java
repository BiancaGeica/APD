package oneProducerOneConsumer;

/**
 * DO NOT MODIFY
 */
public class Producer implements Runnable {
    private final Buffer buffer;

    public Producer(Buffer buffer) {
        this.buffer = buffer; // asociaza adresa bufferului local cu bufferul general
    }

    @Override
    public void run() {
        for (int i = 0; i < Main.N; i++) {
            buffer.put(i); // pune fiecare valoare pe pozitia ei
        }
    }

}
