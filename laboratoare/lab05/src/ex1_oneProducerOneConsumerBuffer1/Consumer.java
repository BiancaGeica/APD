package ex1_oneProducerOneConsumerBuffer1;

import ex1_oneProducerOneConsumerBuffer1.Buffer;
import ex1_oneProducerOneConsumerBuffer1.Main;

/**
 * DO NOT MODIFY
 */
public class Consumer implements Runnable {
    private final ex1_oneProducerOneConsumerBuffer1.Buffer buffer; // primeste bufferul de la main

    public Consumer(Buffer buffer) {
        this.buffer = buffer; // constructor prin care asociaza bufferul primit din main cu adresa din functie
    }

    @Override
    public void run() {
        for (int i = 0; i < Main.N; i++) { // trece prin pozitiile valorilor din buffer
            int value = buffer.get(); // ia valoarea din buffer si o pune intr-o variabila locala
            if (value != i) {
                System.out.println("Wrong value. I was supposed to get " + i + " but I received " + value);
                System.exit(1);
            }
        }
        System.out.println("I finished Correctly");
    }

}