package ex4_readersWriters.conditionedSynchronization;

import java.util.concurrent.Semaphore;

public class Reader extends Thread {
    private final int id;
    private final int number_of_reads;
    private final long wait_time_ms;
    private final ReaderWriterSharedVars shared_vars; // folosesc campul sa accesez variabilele create mai devreme
    private double start_time;
    private double completion_time;

    public Reader(int id, int number_of_reads, long wait_time_ms, ReaderWriterSharedVars shared_vars) {
        this.id = id;
        this.number_of_reads = number_of_reads;
        this.wait_time_ms = wait_time_ms;
        this.shared_vars = shared_vars;
    }

    @Override
    public void run() {
        this.start_time = System.currentTimeMillis() / 1000.0;

        for (int i = 0; i < number_of_reads; i++) {
            // TODO: add the synchronization
            try {
                // pas 1) incrementez numarul de cititori, dar pt ca incrementarea nu este operatie atomica, ii pun mutex
                shared_vars.mutexNumberReaders.acquire();
                shared_vars.nrReaders++;

                // pas 2) verific daca sunt primul cititor, atunci trebuie sa rezerv zona sa nu mai intre scriitori
                if (shared_vars.nrReaders - 1 == 0) {
                    shared_vars.mutexResursaComuna.acquire();
                }

                // pas 3) dau unlock mutexului pentru incrementarea variabilei
                shared_vars.mutexNumberReaders.release();

                // pas 4) citire din resursa comuna
                read();

                // pas 5) dupa ce a terminat unul din cititori trebuie actualizata variabila care contorizeaza cititorii
                shared_vars.mutexNumberReaders.acquire();
                shared_vars.nrReaders--;

                // pas 6) verific daca sunt ultimul cititor, in cazul in care sunt las zona de scriere/citire libera pt scriitori
                if (shared_vars.nrReaders == 0) {
                    shared_vars.mutexResursaComuna.release();
                }

                shared_vars.mutexNumberReaders.release();

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        this.completion_time = System.currentTimeMillis() / 1000.0 - this.start_time;

        System.out.println("Reader with ID = " + this.id + " ended after " + completion_time + "s");
    }

    public double getCompletion_time() {
        return completion_time;
    }

    public void read() {
        System.out.println(Utils.get_current_time_str() + " | Thread " + this.id + " reads " + shared_vars.shared_value);
        try {
            sleep(wait_time_ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
