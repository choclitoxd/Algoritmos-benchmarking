import time
import json
import random
import os
from busqueda.py import binary_search, ternary_search, jump_search

def leer_datos(archivo):
    with open(archivo, 'r') as f:
        return [int(line.strip()) for line in f.readlines()]

# ================= EJECUCIÓN Y MEDICIÓN =================
if __name__ == "__main__":
    tamanos = [10000, 100000, 1000000]
    resultados = []

    print("--- Iniciando Benchmark Busqueda Python ---")

    for tamano in tamanos:
        ruta_archivo = os.path.join("datos", f"datos_{tamano}.txt")
        if not os.path.exists(ruta_archivo):
            print(f"Error: No se encuentra el archivo {ruta_archivo}. Saltando...")
            continue
            
        datos = leer_datos(ruta_archivo)
        
        # ORDENAR ANTES DE BUSCAR (Obligatorio para estas búsquedas)
        datos.sort()
        
        # Seleccionar objetivo aleatorio que exista en la lista
        objetivo = random.choice(datos)

        algoritmos = {
            "Busqueda Binaria": lambda arr, obj: binary_search.search(arr, obj),
            "Busqueda Ternaria": lambda arr, obj: ternary_search.search(0, len(arr)-1, obj, arr),
            "Jump Search": lambda arr, obj: jump_search.search(arr, obj)
        }

        print(f"\nProcesando {tamano} elementos...")
        for nombre, func in algoritmos.items():
            
            inicio = time.perf_counter()
            func(datos, objetivo)
            fin = time.perf_counter()
            
            tiempo_ms = (fin - inicio) * 1000
            
            resultados.append({
                "Lenguaje": "Python",
                "Algoritmo": nombre,
                "Tamano": tamano,
                "Tiempo_ms": round(tiempo_ms, 5)
            })
            print(f"Python - {nombre} ({tamano}): {tiempo_ms:.5f} ms")

    with open('resultados_busqueda_python.json', 'w') as f:
        json.dump(resultados, f, indent=4)
    print("\n--- Benchmark finalizado. Resultados guardados en resultados_busqueda_python.json ---")
