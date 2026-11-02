package condicion.carrera;

public class Contador {
	
	private int valor = 0;
	
	public void incrementar() { // parámetro Object cerrojo
		// Cálculo costoso
		
		synchronized (this) { // puedo usar el cerrojo pasado como parámetro
			valor++; // Región crítica -> Debo aplicar exclusión mutua
		}
		
		// int tmp = valor; -> Leyendo el valor
		// tmp = tmp + 1; -> Calculando el nuevo valor
		// valor = tmp; -> Actualizando el valor
		// Operación no atómica -> Puede ocurrir una condición de carrera
	
	}
	
	public int getValor() {
		return this.valor;
	}

}
