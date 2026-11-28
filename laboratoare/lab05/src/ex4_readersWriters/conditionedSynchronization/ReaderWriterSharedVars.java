package ex4_readersWriters.conditionedSynchronization;

import java.util.concurrent.Semaphore;

public class ReaderWriterSharedVars {
    // The value to read/write
    volatile int shared_value;
    // TODO: Add semaphores and anything else needed for synchronization
    // Semaphore s;
    Semaphore mutexNumberReaders;
    Semaphore mutexResursaComuna;
    int nrReaders;


    ReaderWriterSharedVars(int init_shared_value) {
        this.shared_value = init_shared_value;
        //this.s = new Semaphore(1);
        this.mutexNumberReaders = new Semaphore(1);
        this.mutexResursaComuna = new Semaphore(1);
        this.nrReaders = 0;
    }

}
