package ex4_readersWriters.writerPriority;

import java.util.concurrent.Semaphore;

public class ReaderWriterSharedVars {
    // The value to read/write
    volatile int shared_value;
    // TODO: Add semaphores and anything else needed for synchronization
    // Semaphore s;
    int readers; // cititorii care citesc din zona de memorie
    int writers; // scriitorii care scriu in zona de memorie
    int waiting_readers; // cititorii care asteapta sa intre in zona de memorie
    int waiting_writers; // scriitorii care asteapta sa intre in zona de memorie

    Semaphore sem_writer; // folosit pt a pune scriitorii in zona de astepare cand avem cititori in ea
    Semaphore sem_reader; // folosit pt a pune cititorii in zona de asteptare cand avem un scriitor in ea
                          // SAU DACA AVEM SCRIITORI IN ASTEPTARE PENTRU CA EI AU PRIORITATE
    Semaphore mutex;

    ReaderWriterSharedVars(int init_shared_value) {
        this.shared_value = init_shared_value;
        //this.s = new Semaphore(1);
        this.readers = 0;
        this.writers = 0;
        this.waiting_readers = 0;
        this.waiting_writers = 0;

        sem_writer = new Semaphore(0);
        sem_reader = new Semaphore(0);

        mutex = new Semaphore(1);
    }

}
