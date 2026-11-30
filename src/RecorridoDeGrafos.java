import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

//REFERENCIA: Seccion 15.4 (pag. 443 - 447)
public class RecorridoDeGrafos {
	public static final int CLAVE = -1; // Valor para indicar que un vertice NO ha sido visitado

	public static int[] recorrerAnchura(GrafoMatriz g, String org) throws Exception {
		int w, v;
		int[] m; // Arreglo para marcar visibilidad y nivel/distancia

		v = g.numVertice(org);
		if (v < 0) {
			throw new Exception("El vértice origen no existe");
		}
		Queue<Integer> cola = new LinkedList<>();
		m = new int[g.numVerts];

		// Inicializa todos los vértices como NO marcados
		for (int i = 0; i < g.numVerts; i++) {
			m[i] = CLAVE;
		}

		m[v] = 0; // El vértice origen se marca con distancia 0
		cola.add(v);

		System.out.println("\n--- Recorrido en Anchura (BFS) desde '" + org + "' ---");

		while (!cola.isEmpty()) {
			w = cola.poll();
			System.out.println("Vértice visitado: " + g.verts[w].nomVertice());

			// Explora todos los vértices adyacentes a 'w' en la matriz
			for (int u = 0; u < g.numVerts; u++) {
				if ((g.matAd[w][u] == 1) && (m[u] == CLAVE)) {
					m[u] = m[w] + 1; // Marca el vértice con la distancia en aristas
					cola.add(u);
				}
			}
		}
		return m;
	}


	public static int[] recorrerProfundidad(GrafoAdcia g, String org) throws Exception {
		int v, w;
		Stack<Integer> pila = new Stack<>();
		int[] m;

		v = g.numVertice(org);
		if (v < 0) {
			throw new Exception("El vértice origen no existe");
		}

		m = new int[g.numVerts];

		// Inicializa todos los vértices como NO marcados
		for (int i = 0; i < g.numVerts; i++) {
			m[i] = CLAVE;
		}

		m[v] = 0; // Marca origen
		pila.push(v);

		System.out.println("\n--- Recorrido en Profundidad (DFS) desde '" + org + "' ---");

		while (!pila.isEmpty()) {
			w = pila.pop();
			System.out.println("Vértice visitado: " + g.tablAdc[w].nomVertice());

			// Recorre la lista de arcos adyacentes del vértice 'w'
			for (Arco arco : g.tablAdc[w].lad) {
				int k = arco.getDestino(); // Vértice adyacente
				if (m[k] == CLAVE) {
					m[k] = 1; // Marca el vértice como visitado
					pila.push(k);
				}
			}
		}
		return m;
	}

}
