package multipleProducersMultipleConsumers;
import java.util.concurrent.ArrayBlockingQueue;

public class Buffer {
	ArrayBlockingQueue<Integer> queue = new ArrayBlockingQueue<>(100);

	void put(int value) {
		try {
            queue.put(value);
        } catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	int get() {
		try {
            int result = -1;
			result = queue.take();

			return result;
        } catch (InterruptedException e) {
			e.printStackTrace();
		}

		return -1;
	}
}
