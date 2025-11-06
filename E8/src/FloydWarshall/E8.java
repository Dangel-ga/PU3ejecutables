package FloydWarshall;

import java.util.Scanner;

public class E8 {

    static final int INF = 99999; // Valor que representa "infinito" (no hay conexión)

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("PROGRAMA ALGORITMO DE FLOYD WARSHALL");
        System.out.println("MATERIA: ESTRUCTURA Y ORGANIZACION DE DATOS");
        System.out.println("ESTE PROGRAMA CALCULA LA DISTANCIA MÁS CORTA DE RECORRER UN GRAFO");

        System.out.print("INGRESE EL NUMERO DE VERTICES DE UN GRAFO: ");
        int V = sc.nextInt();
        sc.nextLine(); // limpia el '\n' después del número

        int[][] grafo = new int[V][V];

        System.out.println("\nINGRESE LA MATRIZ DE ADYACENCIA DEL GRAFO: ");
        System.out.println("USE " + INF + " SI NO HAY CONEXIÓN ENTRE DOS VÉRTICES.");
        System.out.println("(POR EJEMPLO: 0 3 99999 7)");

        // Leer la matriz de adyacencia
        for (int i = 0; i < V; i++) {
            System.out.print("Fila " + i + ": ");
            for (int j = 0; j < V; j++) {
                grafo[i][j] = sc.nextInt();
            }
            sc.nextLine(); // consume el '\n' restante de la fila
        }

        // Ejecutar el algoritmo de Floyd-Warshall
        floydWarshall(grafo, V);

        // Pausa final (compatible)
        System.out.println("\nPresiona Enter para salir...");
        sc.nextLine(); // espera el Enter del usuario

        sc.close();
        System.out.println("Continuando con el programa...");
    }

    public static void floydWarshall(int[][] grafo, int V) {
        int[][] dist = new int[V][V];

        // Inicializamos la matriz de distancias igual que la del grafo
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = grafo[i][j];
            }
        }

        // Aplicar el algoritmo de Floyd-Warshall (con comprobación de INF)
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    // Sólo combinar si i->k y k->j son caminos válidos
                    if (dist[i][k] != INF && dist[k][j] != INF) {
                        int posible = dist[i][k] + dist[k][j];
                        if (posible < dist[i][j]) {
                            dist[i][j] = posible;
                        }
                    }
                }
            }
        }

        // Mostrar resultados
        imprimirMatriz(dist, V);
    }

    public static void imprimirMatriz(int[][] dist, int V) {
        System.out.println("\nMATRIZ CON LAS DISTANCIAS MÁS CORTAS ENTRE TODOS LOS PARES DE VÉRTICES:");

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (dist[i][j] == INF) {
                    // versión compatible: imprimir directamente con tabulación
                    System.out.print("INF\t");
                } else {
                    System.out.print(dist[i][j] + "\t");
                }
            }
            System.out.println();
        }
        System.err.println("\nESTE PROGRAMA FUE ELABORADO POR:");
        System.err.println("Gaona Alcantar Diego Angel");
    }
}


