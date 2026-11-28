package ex1_oneProducerOneConsumerBuffer1;

import java.util.concurrent.Semaphore;

public class Buffer {
    private int a;
    private final Semaphore semProd;
    private final Semaphore semCons;

    Buffer() {
        this.semProd = new Semaphore(1); // numarul de sloturi din buffer goale
        this.semCons = new Semaphore(0); // numarul de sloturi pline din buffer
    }

    void put(int value) {
        try {
            semProd.acquire(); // decrementez semaforul pentru producatori, adica anunt ca alt producator nu are voie sa intre sa puna chestii in buffer pt ca
                               // nu mai exista spatiu in care sa puna chestii
            a = value;
            semCons.release(); // anunt consumatorii ca au ce lua din buffer
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    int get() {
        // return a;
        int value = 0;
        try {
            semCons.acquire();
            value = a;
            semProd.release(); // producatorul primeste permisiunea sa scrie valoarea urmatoare, deci nu pot sa returnez
            // dupa asta pt ca o sa returnez valoarea urmatoare pusa in buffer si valoarea curenta ramane in aer
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return value;
    }
}
