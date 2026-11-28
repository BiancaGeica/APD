package ex4_readersWriters.writerPriority;

public class Reader extends Thread {
    private final int id;
    private final int number_of_reads;
    private final long wait_time_ms;
    private final ReaderWriterSharedVars shared_vars;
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
                // pas 1) lock mutex pe zona critica
                shared_vars.mutex.acquire();

                // pas 2) verificare daca am vreun writer in zona critica sau daca este vreunul in asteptare
                if (shared_vars.writers > 0 || shared_vars.waiting_writers > 0) {
                    shared_vars.waiting_readers++;
                    // daca am vreun scriitor in zona critica pun cititorul in asteptare
                    shared_vars.mutex.release();

                    // incrementez semaforul pentru cititori
                    shared_vars.sem_reader.acquire();
                }

                // pas 3) daca nu am scriitori nicaieri adaug cititorul in zona critica
                shared_vars.readers++;

                // pas 4) verific daca am cititori care asteapta
                if (shared_vars.waiting_readers > 0) {
                    // las fiecare cititor sa citeasca, dar inainte actualizez contorul de cititori care asteapta
                    shared_vars.waiting_readers--;
                    shared_vars.sem_reader.release();
                } else {
                    shared_vars.mutex.release();
                }

                // pas 5) las cititorul sa citeasca, apoi iau mutexul ca sa actualizez contorul
                read();
                shared_vars.mutex.acquire();
                shared_vars.readers--;

                // pas 6) verific daca mai am scriitori care asteapta ca sa le dau prioritate
                if (shared_vars.readers == 0 && shared_vars.waiting_writers > 0) {
                    shared_vars.waiting_writers--;
                    shared_vars.sem_writer.release();
                } else {
                    shared_vars.mutex.release();
                }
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
