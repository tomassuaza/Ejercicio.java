// Metodo recursivo para encontrar el máximo en un arreglo de enteros usando divide y vencerás.

public class MaxFinder {

    // Método recursivo para encontrar el máximo
    public static int findMax(int[] arr, int inicio, int fin) {
        // Caso base: si queda un solo elemento, ese es el máximo
        if (inicio == fin) {
            return arr[inicio];
        }

        // Dividir el arreglo en dos mitades
        int medio = (inicio + fin) / 2;

        // Encontrar el máximo en la mitad izquierda y derecha
        int max_left = findMax(arr, inicio, medio);
        int max_right = findMax(arr, medio + 1, fin);

        // Combinar resultados: devolver el mayor de los dos
        return Math.max(max_left, max_right);
    }

    public static void main(String[] args) {
        int[] datos = {3, 1, 9, 8, 5};
        int maximo = findMax(datos, 0, datos.length - 1);
        System.out.println("El valor máximo es: " + maximo);
    }
}
