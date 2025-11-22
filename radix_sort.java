import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class radix_sort {

    // Función para obtener el valor máximo del arreglo
    public static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // Conteo por dígitos (Counting Sort adaptado para Radix)
    public static void countingSort(int[] arr, int exp) {
        int[] salida = new int[arr.length];
        int[] count = new int[10];

        // Contar las apariciones
        for (int i = 0; i < arr.length; i++) {
            int index = (arr[i] / exp) % 10;
            count[index]++;
        }

        // Ajustar posiciones
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Construir arreglo ordenado por el dígito actual
        for (int i = arr.length - 1; i >= 0; i--) {
            int index = (arr[i] / exp) % 10;
            salida[count[index] - 1] = arr[i];
            count[index]--;
        }

        // Copiar a arr
        for (int i = 0; i < arr.length; i++) {
            arr[i] = salida[i];
        }
    }

    // Método principal Radix Sort
    public static void radixSort(int[] arr) {
        int max = getMax(arr);

        // Ordenar por dígitos: unidades, decenas, centenas...
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }

    public static void main(String[] args) {
        try {
            // Leer datos del archivo
            Scanner sc = new Scanner(new File("numeros.txt"));
            ArrayList<Integer> lista = new ArrayList<>();

            while (sc.hasNextInt()) {
                lista.add(sc.nextInt());
            }
            sc.close();

            // Pasar a arreglo
            int[] numeros = new int[lista.size()];
            for (int i = 0; i < lista.size(); i++) {
                numeros[i] = lista.get(i);
            }

            // Ordenar con Radix Sort
            radixSort(numeros);

            // Guardar salida
            FileWriter fw = new FileWriter("salida.txt");
            for (int n : numeros) {
                fw.write(n + " ");
            }
            fw.close();

            System.out.println("Proceso terminado. Revisa salida.txt");

        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        }
    }
}
