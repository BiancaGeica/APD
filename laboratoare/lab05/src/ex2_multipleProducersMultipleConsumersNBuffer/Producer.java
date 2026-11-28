package ex2_multipleProducersMultipleConsumersNBuffer;

import ex2_multipleProducersMultipleConsumersNBuffer.Buffer;
import ex2_multipleProducersMultipleConsumersNBuffer.Main;

/**
 * DO NOT MODIFY
 */
public class Producer implements Runnable {
    private final ex2_multipleProducersMultipleConsumersNBuffer.Buffer buffer;
    private final int id;

    public Producer(Buffer buffer, int id) {
        this.buffer = buffer;
        this.id = id;
    }

    @Override
    public void run() {
        for (int i = 0; i < Main.N; i++) {
            buffer.put(i);
        }
        System.out.println("Producer " + id + " finished Correctly");
    }

}
