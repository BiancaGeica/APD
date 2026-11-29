package sampleExecutorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

	public static void main(String[] args) {
		AtomicInteger inQueue = new AtomicInteger(0); // tine minte cate taskuri sunt neterminate
		ExecutorService tpe = Executors.newFixedThreadPool(4); // creeaza un thread pool cu 4 threaduri (4 threaduri care in momentul asta nu fac nimic)

		inQueue.incrementAndGet(); // contor pt a ne da seama cand se termina treaba
		tpe.submit(new MyRunnable("files", tpe, inQueue)); // creeaza primul task
	}
}
