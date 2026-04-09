import java.io.*;
import java.nio.file.*;
import java.util.*;
import algoritmos.java.*;

public class Main {
    static final List<Integer> TAMANOS_VALIDOS = Arrays.asList(10000, 100000, 1000000);

    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            System.out.println("Error: Debe especificar un tamaño de datos.");
            System.out.println("Uso: java Main <tamaño>");
            System.out.println("Tamaños soportados: 10000, 100000, 1000000");
            return;
        }

        int tamano;
        try {
            tamano = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Error: El tamaño debe ser un número entero.");
            return;
        }

        if (!TAMANOS_VALIDOS.contains(tamano)) {
            System.out.println("Error: Tamaño no válido. Use: 10000, 100000 o 1000000");
            return;
        }

        String rutaArchivo = "datos/datos_" + tamano + ".txt";
        if (!Files.exists(Paths.get(rutaArchivo))) {
            System.out.println("Error: No se encuentra el archivo " + rutaArchivo);
            System.out.println("Por favor ejecute primero: python generador_datos.py");
            return;
        }

        System.out.println("--- Iniciando Benchmark para " + tamano + " elementos ---");
        System.out.println("Lenguaje,Algoritmo,Tamano,Tiempo_ms");

        int[] datosOriginales = leerDatos(rutaArchivo, tamano);
        
        // Ejecución individual de algoritmos
        evaluarAlgoritmo("Shaker Sort", datosOriginales, tamano, 1);
        evaluarAlgoritmo("Dual-Pivot QuickSort", datosOriginales, tamano, 2);
        evaluarAlgoritmo("Heap Sort", datosOriginales, tamano, 3);
        evaluarAlgoritmo("Merge Sort", datosOriginales, tamano, 4);
        evaluarAlgoritmo("Radix Sort", datosOriginales, tamano, 5);
        
        System.out.println("--- Benchmark finalizado ---");
    }

    private static void evaluarAlgoritmo(String nombre, int[] datos, int tamano, int idAlgoritmo) {
        int[] arr = datos.clone();
        
        long inicio = System.nanoTime();
        
        switch (idAlgoritmo) {
            case 1: ShakerSort.sort(arr); break;
            case 2: DualPivotQuickSort.sort(arr, 0, arr.length - 1); break;
            case 3: HeapSort.sort(arr); break;
            case 4: MergeSort.sort(arr, 0, arr.length - 1); break;
            case 5: RadixSort.sort(arr, arr.length); break;
        }
        
        long fin = System.nanoTime();
        
        double tiempoMs = (fin - inicio) / 1_000_000.0;
        System.out.println("Java," + nombre + "," + tamano + "," + tiempoMs);
    }

    private static int[] leerDatos(String archivo, int tamano) throws IOException {
        int[] arr = new int[tamano];
        List<String> lineas = Files.readAllLines(Paths.get(archivo));
        for (int i = 0; i < tamano; i++) {
            arr[i] = Integer.parseInt(lineas.get(i).trim());
        }
        return arr;
    }
}
