package sampleExecutorService;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

public class MyRunnable implements Runnable {
	private final String path;
	private final ExecutorService tpe;
	private final AtomicInteger inQueue;

	public MyRunnable(String path, ExecutorService tpe, AtomicInteger inQueue) {
		this.path = path; // calea folderului radacina
		this.tpe = tpe; // multimea de threaduri pregatite sa execute taskurile
		this.inQueue = inQueue; // coada de taskuri
	}

	@Override
	public void run() {
		File file = new File(path); // ia obiectul (fisierul/directorul) de la path-ul mentionat
		if (file.isFile()) {
			System.out.println(file.getPath()); // daca este fisier returnez path
		} else if (file.isDirectory()) { // daca este director caut in continuare fisierele
			File[] files = file.listFiles(); // adauga copiii directorului in coada

			if (files != null) {
				for (File f : files) { // parcurge copiii directorului
					inQueue.incrementAndGet(); // marire contor coada
					tpe.submit(new MyRunnable(f.getPath(), tpe, inQueue)); // lansez cate un task pentru fiecare copil gasit
				}
			}
		}

		int left = inQueue.decrementAndGet(); // dupa ce am terminat de evaluat fisierul/directorul curent
		if (left == 0) { // daca am terminat taskurile
			tpe.shutdown(); // elimin coada (pool-ul de taskuri)
		}
	}
}
