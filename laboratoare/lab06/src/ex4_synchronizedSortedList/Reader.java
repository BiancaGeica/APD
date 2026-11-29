package ex4_synchronizedSortedList;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Semaphore;

public class Reader extends Thread {
    private final String filename;
    private final List<Integer> list;

    private final Semaphore bariera;

    public Reader(String filename, List<Integer> list, Semaphore bariera) {
        super();
        this.filename = filename;
        this.list = list;
        this.bariera = bariera;
    }

    @Override
    public void run() {
        try {
            Scanner scanner = new Scanner(new File(filename));
                while (scanner.hasNextInt()) {
                    synchronized (list) {
                        list.add(scanner.nextInt());
                    }
                }
            bariera.release();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
