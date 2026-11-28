package ex2_multipleProducersMultipleConsumersNBuffer;

import ex2_multipleProducersMultipleConsumersNBuffer.LimitedQueue;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Buffer {
    
    Queue<Integer> queue;
    Semaphore semProd;
    Semaphore semCons;
    Semaphore mutex;
    
    public Buffer(int size) {
        queue = new LimitedQueue<>(size);
        this.semProd = new Semaphore(size); // size sloturi libere in buffer
        this.semCons = new Semaphore(0); // 0 sloturi de unde pot lua consumatorii chestii
        this.mutex = new Semaphore(1); // nu stiu cum ar trebui sa pun synchronized aici so here we go
    }

	public void put(int value) {
        // queue.add(value);
        try {
            semProd.acquire();

            mutex.acquire();
            queue.add(value);
            mutex.release();

            semCons.release();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
	}

	public int get() {
//        int a = -1;
//        Integer result = queue.poll();
//        if (result != null) {
//            a = result;
//        }
//        return a;
        int a = -1;

        try {
            semCons.acquire();

            mutex.acquire();
            Integer result = queue.poll();
            if (result != null) {
                a = result;
            }
            mutex.release();

            semProd.release();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return a;
	}
}
