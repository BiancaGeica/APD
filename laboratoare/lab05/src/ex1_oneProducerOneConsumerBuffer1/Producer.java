package ex1_oneProducerOneConsumerBuffer1;

import ex1_oneProducerOneConsumerBuffer1.Buffer;
import ex1_oneProducerOneConsumerBuffer1.Main;

/**
 * DO NOT MODIFY
 */
public class Producer implements Runnable {
    private final ex1_oneProducerOneConsumerBuffer1.Buffer buffer;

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