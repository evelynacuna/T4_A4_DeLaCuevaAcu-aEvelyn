
public class Vertice {
	
	String nombre;
	int numVertice;
	
	public Vertice(String x){
		nombre = x;
		numVertice = -1;
	}
	
	public String nomVertice() { //Devuelve el identificador del vertice 
		return nombre;
		
	}
	
	public boolean equals (Vertice n) { // Devuelve true si dos vertices tienen el mismo nombre 
		return nombre.equals(n.nombre);
	}
	
	public void asigVert(int n) { //Establece el numero o indice del vertice 
		numVertice = n;
	}
	
	public String toString() {//Retorna las caracteristicas del vertice 
		return nombre + " (" + numVertice + ")";
	}
	
	
	

}
