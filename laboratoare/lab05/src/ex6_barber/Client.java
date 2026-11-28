package ex6_barber;

public class Client extends Thread {
    private final int id;

    public Client(int id) {
        super();
        this.id = id;
    }

    @Override
    public void run() {
        // TODO
        try {
            Main.mutex_chairs.acquire();
            if (Main.chairs > 0) {
                // client occupies a seat
                Main.chairs--;

                System.out.println("Client " + id + " is waiting for haircut");
                System.out.println("Available seats: " + Main.chairs);

                Main.sem_clients.release();
                Main.mutex_chairs.release();

                Main.sem_barber_ready.acquire();

                // TODO

                System.out.println("Client " + id + " is served by the barber");

                Main.leftClients[id] = Main.SERVED_CLIENT;
            } else {
                // TODO
                System.out.println("Client " + id + " left unserved");
                Main.leftClients[id] = Main.UNSERVED_CLIENT;

                Main.mutex_chairs.release();
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
