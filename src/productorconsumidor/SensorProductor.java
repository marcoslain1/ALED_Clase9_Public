package productorconsumidor;

public class SensorProductor extends Thread {

	Buffer b;
	
	public SensorProductor(Buffer b) {
		this.b = b;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			boolean guardado = b.guardar(i);
			
			// Espera activa hasta que consiga guardar valor
			while(!guardado) {
				guardado = b.guardar(i);
			}
		}
	}
	
}
