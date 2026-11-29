package ex1_multipleProducersMultipleConsumers;

import java.util.concurrent.ArrayBlockingQueue;

public class Buffer {
	ArrayBlockingQueue<Integer> value = new ArrayBlockingQueue<Integer>(Main.N); // intre <> se pot pune doar clase, iar echivalentul lui int este Integer

	void put(int value) {
		try {
			this.value.put(value);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

	int get() {
		int something = 0;
		try {
			something = this.value.take();
		} catch (InterruptedException e) {
            e.printStackTrace();
        }

		return something;
	}
}
