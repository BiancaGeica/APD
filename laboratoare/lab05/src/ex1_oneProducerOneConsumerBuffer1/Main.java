package ex1_oneProducerOneConsumerBuffer1;

import ex1_oneProducerOneConsumerBuffer1.Buffer;
import ex1_oneProducerOneConsumerBuffer1.Consumer;
import ex1_oneProducerOneConsumerBuffer1.Producer;

/**
 * DO NOT MODIFY
 */
public class Main {
    public static final int N = 1000000; // nr de valori produse si consumate

    public static void main(String[] args) {
        ex1_oneProducerOneConsumerBuffer1.Buffer buffer = new Buffer(); // se creeaza un singur buffer care este dat si producatorului si consumatorului

        Thread[] threads = new Thread[2]; // vectorul pentru cele doua threaduri
        threads[0] = new Thread(new Producer(buffer)); // threadul pentru producator
        threads[1] = new Thread(new Consumer(buffer)); // threadul pentru consumator

        for (int i = 0; i < 2; i++) { // bucla de pornire a celor doua threaduri
            threads[i].start();
        }
        for (int i = 0; i < 2; i++) {
            try {
                threads[i].join(); // threadul main este pus sa astepte cele doua threaduri sa isi termine treaba
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
/* DO NOT MODIFY */