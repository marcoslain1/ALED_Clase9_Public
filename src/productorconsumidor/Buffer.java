package productorconsumidor;

public class Buffer {
	
	private int dato = -1;
	private boolean lleno = false;
	
	// Productora -> P
	public synchronized boolean guardar(int dato) {
		if (!lleno) {
			this.dato = dato;
			this.lleno = true;
			System.out.println("Guardado valor: " + dato);
			return true;
		}
		return false;
	}
	
	// Consumidora -> C
	public synchronized int sacar() {
		if (lleno) {
			this.lleno = false;
			System.out.println("Sacado valor: " + dato);
			return dato;
		}
		return -1;
	}
	
}
