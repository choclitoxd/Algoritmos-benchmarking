import time
import json
import sys
import os
from algoritmos.py import (
    shaker_sort,
    dual_pivot_quicksort,
    heap_sort,
    merge_sort,
    radix_sort
)

# Aumentar límite de recursión para QuickSort y MergeSort en arreglos muy grandes
sys.setrecursionlimit(2000000)

def leer_datos(archivo):
    with open(archivo, 'r') as f:
        return [int(line.strip()) for line in f.readlines()]

if __name__ == "__main__":
    tamanos = [10000, 100000, 1000000]
    resultados_totales = []

    algoritmos = {
        "Shaker Sort": lambda arr: shaker_sort.sort(arr),
        "Dual-Pivot QuickSort": lambda arr: dual_pivot_quicksort.sort(arr, 0, len(arr)-1),
        "Heap Sort": lambda arr: heap_sort.sort(arr),
        "Merge Sort": lambda arr: merge_sort.sort(arr, 0, len(arr) - 1),
        "Radix Sort": lambda arr: radix_sort.sort(arr)
    }

    print("--- Iniciando Benchmark Automático Python ---")

    for tamano in tamanos:
        ruta_archivo = os.path.join("datos", f"datos_{tamano}.txt")
        if not os.path.exists(ruta_archivo):
            print(f"Error: No se encuentra el archivo {ruta_archivo}. Saltando...")
            continue

        print(f"\nProcesando {tamano} elementos...")
        datos_originales = leer_datos(ruta_archivo)
        
        for nombre, func in algoritmos.items():
            # Advertencia: Shaker Sort es O(n^2), para 1M puede tardar mucho en Python
            if nombre == "Shaker Sort" and tamano == 1000000:
                print(f"Python - {nombre} ({tamano}): Saltado (demasiado lento)")
                continue

            arr_copia = datos_originales.copy()
            
            inicio = time.perf_counter()
            func(arr_copia)
            fin = time.perf_counter()
            
            tiempo_ms = (fin - inicio) * 1000
            
            resultados_totales.append({
                "Lenguaje": "Python",
                "Algoritmo": nombre,
                "Tamano": tamano,
                "Tiempo_ms": round(tiempo_ms, 2)
            })
            print(f"Python - {nombre} ({tamano}): {tiempo_ms:.2f} ms")

    # Guardar todos los resultados en un solo archivo
    with open('resultados_python.json', 'w') as f:
        json.dump(resultados_totales, f, indent=4)
    
    print(f"\n--- Benchmark finalizado. Resultados guardados en resultados_python.json ---")
