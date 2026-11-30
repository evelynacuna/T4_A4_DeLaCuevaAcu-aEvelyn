import java.util.LinkedList;

public class VerticeAdy {
	String nombre;
	int numVertice;
	LinkedList<Arco> lad; //Lista de adyacencia de arcos que salen de este vertice 
	
	public VerticeAdy(String x) {
		nombre = x;
		numVertice = -1;
		lad = new LinkedList<Arco>();
	}
	
	public String nomVertice() {
		return nombre;
	}
	
	public boolean equals(Object n) {
		VerticeAdy v = (VerticeAdy)n;
		return nombre.equals(v.nombre);
	}
	
	public void asigVert(int n) {
		numVertice = n;
	}
	
	public String toString() {
		return nombre + " (" + numVertice + ")";
	}
}
