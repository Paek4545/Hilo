package EjemploHilos;

public class Hilo extends Thread{
		
	@Override
	public void run() {
		System.out.println("Hilo ejecutándose con clase Thread");
	}
}
