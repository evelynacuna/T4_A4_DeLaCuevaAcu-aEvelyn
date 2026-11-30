
public class GrafoAdcia {
	int numVerts;
	static int maxVerts = 20;
	VerticeAdy[] tablAdc;
	
	//Constructor por defecto
	public GrafoAdcia() {
		this(maxVerts);
	}
	
	//Contructor con numero maximo de vertices 
	public GrafoAdcia(int mx) {
		tablAdc = new VerticeAdy[mx];
		numVerts = 0;
	}
	
	//Busca un vertice por su nombre y develve su posicion (-1 si no existe)
	public int numVertice(String vs) {
		VerticeAdy v = new VerticeAdy(vs);
		boolean encontrado = false;
		int i = 0;
		for(;(i<numVerts) && !encontrado;) {
			encontrado = tablAdc[i].equals(v);
			if(!encontrado)i++;
		}
		return (i<numVerts)? i: -1;
	}
	
	//Inserta un nuevo vertice en el directorio si no esta presente
	public void nuevoVertice(String nom) {
		boolean esta = numVertice(nom) >= 0;
		if(!esta) {
			VerticeAdy v = new VerticeAdy(nom);
			v.asigVert(numVerts);
			tablAdc[numVerts] = v;
		}
	}
	
	//agrega un arco desde el vertice 'a' hacia el vertice 'b'
	public void nuevoArco(String a, String b) throws Exception{
		if(!adyacente(a,b)) {
			int va = numVertice(a);
			int vb = numVertice(b);
			if(va < 0 || vb < 0) throw new Exception ("Vertice no existe");
			Arco ab = new Arco(vb);
			tablAdc[va].lad.addFirst(ab);
		}
		
	}
	
	//Verifica si existe una conexion directa entre los vertices 'a' y 'b' 
	
	public boolean adyacente(String a, String b) throws Exception{
		int va = numVertice(a);
		int vb = numVertice(b);
		if(va< 0|| vb<0) throw new Exception ("Vertice no existe");
		
		for(Arco arco : tablAdc[va].lad) {
			if(arco.getDestino() == vb) {
				return true;
			}
		}
		return false;
	}
	
	//Metodo auxiliar para imprimir las listas de adyacencia en consola 
	public void mostrarGrafo() {
		for(int i = 0; i< numVerts; i++) {
			System.out.println(tablAdc[i].nomVertice() + " -> ");
			for(Arco arco : tablAdc[i].lad) {
				System.out.println(tablAdc[arco.getDestino()].nomVertice());
			}
			System.out.println();
		}
	}
}
