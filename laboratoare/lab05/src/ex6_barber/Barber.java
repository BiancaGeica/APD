package ex6_barber;

public class Barber extends Thread {
    @Override
    public void run() {
        int servedClients = 0;

        do {
            // TODO
            try {
                Main.sem_clients.acquire();
                Main.mutex_chairs.acquire();

                Main.chairs++;

                Main.sem_barber_ready.release();
                Main.mutex_chairs.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // TODO

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("Barber served client");
            ++servedClients;

        } while (checkIfThereAnyClients());
    }

    private boolean checkIfThereAnyClients() {
        int count = 0;
        for (var client: Main.leftClients) {
            if (client == 0) {
                count++;
            }
        }

        return count != 0;
    }
}
