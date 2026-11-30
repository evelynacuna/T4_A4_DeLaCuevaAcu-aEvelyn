
public class GrafoMatriz {

	int numVerts;
	static int maxVerts = 20;
	Vertice[] verts;
	int[][] matAd;

	// Constructor por defecto (capacidad maxima
	public GrafoMatriz() {
		this(maxVerts);
	}

	// Constructor con limite maximo de vertices personalizado
	public GrafoMatriz(int mx) {
		matAd = new int [mx][mx];
		verts = new Vertice[mx];
		for (int i = 0; i< mx; i++)
			for (int j = 0; j<mx; j++) 
				matAd[i][j] = 0;
				
		numVerts = 0;
			}
			
	//Busca un vertice por nombre y devuelve su indice (-1 si no existe)
	
	public int numVertice (String vs) {
		Vertice v = new Vertice (vs);
		boolean encontrado = false;
		int i = 0;
		for(;(i<numVerts) && !encontrado;) {
			encontrado = verts[i].equals(v);
			if(!encontrado)i++;
			
		}
		return (i<numVerts)? i: -1;
	}
	
	//Inserta un nuevo vertice en el grafo si aun no existe
	public void nuevoVertice(String nom) {
		boolean esta = numVertice(nom)>= 0;
	if(!esta) {
		Vertice v = new Vertice (nom);
		v.asigVert(numVerts);
		verts[numVerts++] = v;
	}
	}
	
	//Añade un nuevo arco indicadndo los nombres de los vertices origen y destino
	public void nuevoArco(String a, String b) throws Exception{
		int va = numVertice(a);
		int vb = numVertice(b);
		
		if(va < 0 || vb < 0) throw new Exception("Vertice no existe");
		matAd[va][vb] = 1;
	}
	
	//Comprueba si dos vertices son adyacentes pasando sus nombres
	public boolean adyacente(String a, String b) throws Exception{
		int va = numVertice(a);
		int vb = numVertice(b);
		if (va < 0 || vb < 0) throw new Exception("Vertice no existe");
		return matAd[va][vb] == 1;
	}
	
	//Comprueba si dos vertices son adyacentes pasando sus indices 
	public boolean adyacente (int va, int vb)throws Exception{
		if (va < 0 || vb < 0)throw new Exception ("Vertice no existente");
		return matAd[va][vb] == 1;
	}
	
	
}
