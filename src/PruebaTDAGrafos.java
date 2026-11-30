import java.util.Scanner;

public class PruebaTDAGrafos {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		GrafoMatriz grafoMatriz = null;
		GrafoAdcia grafoAdcia = null;

		int opcion = 0;

		do {
			System.out.println("\n=============================================");
			System.out.println("   SISTEMA DE GESTIÓN DE TDA GRAFOS (JAVA)   ");
			System.out.println("=============================================");
			System.out.println("1. Representación por Matriz de Adyacencia");
			System.out.println("2. Representación por Listas de Adyacencia");
			System.out.println("3. Ejecutar Recorrido en Anchura (BFS)");
			System.out.println("4. Ejecutar Recorrido en Profundidad (DFS)");
			System.out.println("5. Salir");
			System.out.print("Seleccione una opción (1-5): ");

			opcion = sc.nextInt();

			try {
				switch (opcion) {
					case 1:
						grafoMatriz = menuMatrizAdyacencia(sc, grafoMatriz);
						break;
					case 2:
						grafoAdcia = menuListasAdyacencia(sc, grafoAdcia);
						break;
					case 3:
						ejecutarBFS(sc, grafoMatriz);
						break;
					case 4:
						ejecutarDFS(sc, grafoAdcia);
						break;
					case 5:
						System.out.println("\n¡Programa finalizado exitosamente!");
						break;
					default:
						System.out.println("Opción no válida. Intente nuevamente.");
				}
			} catch (Exception e) {
				System.out.println("Ocurrió un error: " + e.getMessage());
			}
		} while (opcion != 5);

		sc.close();
	}

	// -----------------------------------------------------------------
	// MENÚ PARA MATRIZ DE ADYACENCIA
	// -----------------------------------------------------------------
	static GrafoMatriz menuMatrizAdyacencia(Scanner sc, GrafoMatriz grafoMatriz) throws Exception {
		System.out.println("\n--- SUBMENÚ MATRIZ DE ADYACENCIA ---");
		System.out.println("1. Crear nuevo grafo");
		System.out.println("2. Agregar vértice");
		System.out.println("3. Agregar arco");
		System.out.println("4. Consultar adyacencia entre dos vértices");
		System.out.print("Opción: ");
		int subOp = sc.nextInt();

		switch (subOp) {
			case 1:
				System.out.print("Capacidad máxima de vértices: ");
				int max = sc.nextInt();
				grafoMatriz = new GrafoMatriz(max);
				System.out.println("Grafo con Matriz de Adyacencia creado.");
				break;
			case 2:
				if (grafoMatriz == null) {
					System.out.println("Primero debe crear el grafo (Opción 1).");
					return grafoMatriz;
				}
				System.out.print("Nombre del nuevo vértice: ");
				String vNom = sc.next();
				grafoMatriz.nuevoVertice(vNom);
				System.out.println("Vértice '" + vNom + "' agregado.");
				break;
			case 3:
				if (grafoMatriz == null) {
					System.out.println("Primero debe crear el grafo.");
					return grafoMatriz;
				}
				System.out.print("Vértice Origen: ");
				String orig = sc.next();
				System.out.print("Vértice Destino: ");
				String dest = sc.next();
				grafoMatriz.nuevoArco(orig, dest);
				System.out.println("Arco (" + orig + " -> " + dest + ") agregado.");
				break;
			case 4:
				if (grafoMatriz == null) return grafoMatriz;
				System.out.print("Vértice A: ");
				String vA = sc.next();
				System.out.print("Vértice B: ");
				String vB = sc.next();
				boolean esAdy = grafoMatriz.adyacente(vA, vB);
				System.out.println("¿Existe arco " + vA + " -> " + vB + "? " + (esAdy ? "SÍ" : "NO"));
				break;
		}
		return grafoMatriz;
	}

	// -----------------------------------------------------------------
	// MENÚ PARA LISTAS DE ADYACENCIA
	// -----------------------------------------------------------------
	static GrafoAdcia menuListasAdyacencia(Scanner sc, GrafoAdcia grafoAdcia) throws Exception {
		System.out.println("\n--- SUBMENÚ LISTAS DE ADYACENCIA ---");
		System.out.println("1. Crear nuevo grafo");
		System.out.println("2. Agregar vértice");
		System.out.println("3. Agregar arco");
		System.out.println("4. Mostrar grafo (listas)");
		System.out.print("Opción: ");
		int subOp = sc.nextInt();

		switch (subOp) {
			case 1:
				System.out.print("Capacidad máxima de vértices: ");
				int max = sc.nextInt();
				grafoAdcia = new GrafoAdcia(max);
				System.out.println("Grafo con Listas de Adyacencia creado.");
				break;
			case 2:
				if (grafoAdcia == null) {
					System.out.println("Primero debe crear el grafo.");
					return grafoAdcia;
				}
				System.out.print("Nombre del nuevo vértice: ");
				String vNom = sc.next();
				grafoAdcia.nuevoVertice(vNom);
				System.out.println("Vértice '" + vNom + "' agregado.");
				break;
			case 3:
				if (grafoAdcia == null) {
					System.out.println("Primero debe crear el grafo.");
					return grafoAdcia;
				}
				System.out.print("Vértice Origen: ");
				String orig = sc.next();
				System.out.print("Vértice Destino: ");
				String dest = sc.next();
				grafoAdcia.nuevoArco(orig, dest);
				System.out.println("Arco (" + orig + " -> " + dest + ") agregado.");
				break;
			case 4:
				if (grafoAdcia == null) return grafoAdcia;
				System.out.println("\n--- Estructura del Grafo ---");
				grafoAdcia.mostrarGrafo();
				break;
		}
		return grafoAdcia;
	}

	// -----------------------------------------------------------------
	// RECORRIDO BFS
	// -----------------------------------------------------------------
	static void ejecutarBFS(Scanner sc, GrafoMatriz grafoMatriz) throws Exception {
		if (grafoMatriz == null || grafoMatriz.numVerts == 0) {
			System.out.println("Debe tener un grafo con Matriz de Adyacencia cargado.");
			return;
		}
		System.out.print("Ingrese el vértice de inicio para el recorrido BFS: ");
		String inicio = sc.next();
		RecorridoDeGrafos.recorrerAnchura(grafoMatriz, inicio);
	}

	// -----------------------------------------------------------------
	// RECORRIDO DFS
	// -----------------------------------------------------------------
	static void ejecutarDFS(Scanner sc, GrafoAdcia grafoAdcia) throws Exception {
		if (grafoAdcia == null || grafoAdcia.numVerts == 0) {
			System.out.println("Debe tener un grafo con Listas de Adyacencia cargado.");
			return;
		}
		System.out.print("Ingrese el vértice de inicio para el recorrido DFS: ");
		String inicio = sc.next();
		RecorridoDeGrafos.recorrerProfundidad(grafoAdcia, inicio);
	}
}