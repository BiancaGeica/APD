package sampleExecutorService;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

public class MyRunnable implements Runnable {
	private final String path;
	private final ExecutorService tpe;
	private final AtomicInteger inQueue;

	public MyRunnable(String path, ExecutorService tpe, AtomicInteger inQueue) { // se ocupa cu o singura cale
		this.path = path; // calea de procesat
		this.tpe = tpe; // pool-ul de threaduri
		this.inQueue = inQueue; // contorul de taskuri ramase in coada
	}

	@Override
	public void run() {
		File file = new File(path); // creeaza un obiect file care reprezinta calea din path, este un obiect care indica catre calea respectiva
		if (file.isFile()) { // verifica daca este fisier si nu director
			System.out.println(file.getPath()); // daca este afiseaza path-ul fisierului
		} else if (file.isDirectory()) { // altfel daca a gasit un director
			File[] files = file.listFiles(); // se pun in vector toate path-urile fisierelor si directoarelor din folderul gasit

			if (files != null) {
				for (File f : files) {
					inQueue.incrementAndGet(); // operatie atomica de incrementare, adauga 1 la contorul cozii
					tpe.submit(new MyRunnable(f.getPath(), tpe, inQueue)); // adauga calea noua in coada, task-ul nou
				}
			}
		}

		int left = inQueue.decrementAndGet(); // scoate din coada un task
		if (left == 0) { // daca nu a mai ramas nimic in coada, o elimina
			tpe.shutdown();
		}
	}
}
