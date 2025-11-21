import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class quick_sort {

    // Método QuickSort
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int p = partition(arr, low, high);
            quickSort(arr, low, p - 1);
            quickSort(arr, p + 1, high);
        }
    }

    // Partición
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }

        int tmp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = tmp;

        return i + 1;
    }

    public static void main(String[] args) {

        ArrayList<Integer> lista = new ArrayList<>();

        // Leer numeros.txt
        try {
            File archivo = new File("numeros.txt");
            Scanner lector = new Scanner(archivo);

            while (lector.hasNextInt()) {
                lista.add(lector.nextInt());
            }

            lector.close();

        } catch (Exception e) {
            System.out.println("No se pudo leer el archivo numeros.txt");
            return;
        }

        if (lista.size() == 0) {
            System.out.println("No hay números en el archivo.");
            return;
        }

        // Convertir ArrayList a arreglo
        int[] arr = new int[lista.size()];
        for (int i = 0; i < lista.size(); i++) {
            arr[i] = lista.get(i);
        }

        // Mostrar antes de ordenar
        System.out.println("Antes de ordenar:");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();

        // Ordenar con QuickSort
        quickSort(arr, 0, arr.length - 1);

        // Mostrar después de ordenar
        System.out.println("Después de ordenar (QuickSort):");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();

        // ---------------------------------------
        //   CREAR ARCHIVO DE SALIDA (MUY BÁSICO)
        // ---------------------------------------
        try {
            FileWriter fw = new FileWriter("salida_quicksort.txt");

            fw.write("Números ordenados con QuickSort:\n");
            for (int v : arr) {
                fw.write(v + " ");
            }

            fw.close();
            System.out.println("\nArchivo salida_quicksort.txt creado correctamente.");

        } catch (Exception e) {
            System.out.println("Error al crear el archivo de salida.");
        }
    }
}
