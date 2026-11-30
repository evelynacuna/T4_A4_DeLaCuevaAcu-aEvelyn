
public class Arco {
	int destino; //Indice del vertice destino en la tabla
	double peso; // Peso o costo de la arista (por defecto 1.0)
	
	public Arco (int d) {
		destino = d;
		peso = 1.0;
	}
	
	public Arco(int d, double p) {
		destino = d;
		peso = p;
	}
	
	public int getDestino() {
		return destino;
	}
	
	public boolean equals(Object n) {
		Arco a = (Arco) n;
		return destino == a.destino;
	}
	
	public String toString() {
		return " -> " + destino;
		}
}
