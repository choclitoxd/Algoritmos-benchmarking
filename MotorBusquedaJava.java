import java.io.*;
import java.nio.file.*;
import java.util.*;
import busqueda.java.*;

public class MotorBusquedaJava {
    static final int[] TAMANOS = {10000, 100000, 1000000};

    public static void main(String[] args) throws IOException {
        System.out.println("Lenguaje,Algoritmo,Tamano,Tiempo_ms");
        Random rand = new Random();

        for (int tamano : TAMANOS) {
            int[] datosOriginales = leerDatos("datos/datos_" + tamano + ".txt", tamano);
            
            // ORDENAR ANTES DE BUSCAR (El tiempo de esto NO se cuenta)
            Arrays.sort(datosOriginales);
            
            // Elegir un número objetivo aleatorio que exista en el arreglo
            int objetivo = datosOriginales[rand.nextInt(tamano)];

            evaluarBusqueda("Busqueda Binaria", datosOriginales, tamano, objetivo, 1);
            evaluarBusqueda("Busqueda Ternaria", datosOriginales, tamano, objetivo, 2);
            evaluarBusqueda("Jump Search", datosOriginales, tamano, objetivo, 3);
        }
    }

    private static void evaluarBusqueda(String nombre, int[] arr, int tamano, int objetivo, int idAlgoritmo) {
        long inicio = System.nanoTime(); // --- INICIO DE MEDICIÓN ---
        
        switch (idAlgoritmo) {
            case 1: BinarySearch.search(arr, objetivo); break;
            case 2: TernarySearch.search(0, arr.length - 1, objetivo, arr); break;
            case 3: JumpSearch.search(arr, objetivo); break;
        }
        
        long fin = System.nanoTime();    // --- FIN DE MEDICIÓN ---
        
        // Las búsquedas son tan rápidas que los milisegundos pueden ser 0.00x
        double tiempoMs = (fin - inicio) / 1_000_000.0;
        System.out.println("Java," + nombre + "," + tamano + "," + String.format(Locale.US, "%.5f", tiempoMs));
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
