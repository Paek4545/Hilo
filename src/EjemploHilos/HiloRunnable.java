package EjemploHilos;

public class HiloRunnable implements Runnable{
	// Runnable no tiene el método start, sí que tiene el método run, hay que indicárselo dentro del Thread
	@Override
	public void run() {
		System.out.println("Hilo ejecutándose usando Runnable");
		
	}

	public void start() {
		
		
	}
	
}	
