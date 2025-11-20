package EjemploHilos;

public class Main {

	public static void main(String[] args) {
		
		Hilo proceso1 = new Hilo();
		proceso1.start();
		Thread proceso2 = new Thread(new HiloRunnable());
		proceso2.start();
	}

}
