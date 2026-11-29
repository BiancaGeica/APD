package ex4_synchronizedSortedList;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.Semaphore;

public class Sort extends Thread {
    private final List<Integer> list;

    private final Semaphore bariera;

    public Sort(List<Integer> list, Semaphore bariera) {
        super();
        this.list = list;
        this.bariera = bariera;
    }

    @Override
    public void run() {
        try {
            bariera.acquire();
            Collections.sort(list);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
