import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MatrizInversa {

    public static BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
    public static String entrada;

    public static void imprimirMatriz(double[][] m) {
        for (double[] fila : m) {
            for (double valor : fila) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }

    public static double[][] leerMatriz(int filas, int columnas) throws IOException {
        double[][] m = new double[filas][columnas];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print("Ingrese el valor para la posición [" + i + "][" + j + "]: ");
                entrada = bufer.readLine();
                m[i][j] = Double.parseDouble(entrada);
            }
        }
        return m;
    }

    public static double determinante(double[][] m) {
        return m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
             - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
             + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
    }

    public static double[][] matrizAdjunta(double[][] m) {
        double[][] adj = new double[3][3];

        adj[0][0] =  (m[1][1] * m[2][2] - m[1][2] * m[2][1]);
        adj[0][1] = -(m[1][0] * m[2][2] - m[1][2] * m[2][0]);
        adj[0][2] =  (m[1][0] * m[2][1] - m[1][1] * m[2][0]);

        adj[1][0] = -(m[0][1] * m[2][2] - m[0][2] * m[2][1]);
        adj[1][1] =  (m[0][0] * m[2][2] - m[0][2] * m[2][0]);
        adj[1][2] = -(m[0][0] * m[2][1] - m[0][1] * m[2][0]);

        adj[2][0] =  (m[0][1] * m[1][2] - m[0][2] * m[1][1]);
        adj[2][1] = -(m[0][0] * m[1][2] - m[0][2] * m[1][0]);
        adj[2][2] =  (m[0][0] * m[1][1] - m[0][1] * m[1][0]);

        return adj;
    }

    public static double[][] multiplicarPorEscalar(double[][] m, double escalar) {
        double[][] resultado = new double[m.length][m[0].length];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                resultado[i][j] = m[i][j] * escalar;
            }
        }
        return resultado;
    }

    public static void main(String[] args) throws IOException {

        System.out.println("MATRIZ INVERSA 3x3 ");

        System.out.println("Ingrese la matriz 3x3:");
        double[][] m = leerMatriz(3, 3);

        System.out.println("\nMatriz ingresada:");
        imprimirMatriz(m);

        double det = determinante(m);
        System.out.println("\nDeterminante: " + det);

        if (det == 0) {
            System.out.println("La matriz NO tiene inversa (determinante = 0).");
            System.exit(0);
        }

        double[][] adj = matrizAdjunta(m);
        System.out.println("\nMatriz adjunta:");
        imprimirMatriz(adj);

        double[][] inversa = multiplicarPorEscalar(adj, 1 / det);
        System.out.println("\nMatriz inversa:");
        imprimirMatriz(inversa);
    }
}
