package ex4_readersWriters.writerPriority;

public class Writer extends Thread {
    private final int id;
    private final int number_of_writes;
    private final long wait_time_ms;
    private final ReaderWriterSharedVars shared_vars;
    private double start_time;
    private double completion_time;

    public Writer(int id, int number_of_writes, long wait_time_ms, ReaderWriterSharedVars shared_vars) {
        this.id = id;
        this.number_of_writes = number_of_writes;
        this.wait_time_ms = wait_time_ms;
        this.shared_vars = shared_vars;
    }

    @Override
    public void run() {
        this.start_time = System.currentTimeMillis() / 1000.0;

        for (int i = 0; i < number_of_writes; i++) {
            // TODO: Add synchronization
            try {
                // pas 1) pus lock pe zona critica
                shared_vars.mutex.acquire();

                // pas 2) verificare daca am readers/writers
                if (shared_vars.readers > 0 || shared_vars.writers > 0) {
                    shared_vars.waiting_writers++;
                    shared_vars.mutex.release();

                    shared_vars.sem_writer.acquire();
                }
                shared_vars.writers++;

                shared_vars.mutex.release();

                write();

                shared_vars.mutex.acquire();
                shared_vars.writers--;
                // scriitorii au prioritate, apoi cititorii, altfel eliberez mutexul
                if (shared_vars.waiting_writers > 0) {
                    shared_vars.waiting_writers--;
                    shared_vars.sem_writer.release();
                } else if (shared_vars.waiting_readers > 0) {
                    shared_vars.waiting_readers--;
                    shared_vars.sem_reader.release();
                } else {
                    shared_vars.mutex.release();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        this.completion_time = System.currentTimeMillis() / 1000.0 - this.start_time;
        System.out.println("Writer with ID = " + this.id + " ended after " + completion_time + "s");
    }

    public double getCompletion_time() {
        return completion_time;
    }

    public void write() {
        // This is an example of updating the value based on the previous one.
        // Reading should also be OK for writers, since they have exclusive access.

        // Compute the new value
        int new_value = shared_vars.shared_value + 3;

        // Print an informative message (for debug)

        System.out.println(Utils.get_current_time_str() + " | Writer " + this.id + " writes " + shared_vars.shared_value);
        this.shared_vars.shared_value = new_value;

        // sleep wait_time_ms to simulate a longer write operation
        try {
            sleep(wait_time_ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}