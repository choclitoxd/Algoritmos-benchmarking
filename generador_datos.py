import random
import os

def generar_datos():
    tamanos = [10000, 100000, 1000000]
    os.makedirs("datos", exist_ok=True)
    for tamano in tamanos:
        nombre_archivo = os.path.join("datos", f"datos_{tamano}.txt")
        if not os.path.exists(nombre_archivo):
            print(f"Generando {nombre_archivo} con {tamano} elementos...")
            with open(nombre_archivo, 'w') as f:
                # Escribir números aleatorios de 8 dígitos (10M a 99M)
                for _ in range(tamano):
                    f.write(f"{random.randint(10000000, 99999999)}\n")
            print(f"Archivo {nombre_archivo} creado exitosamente.")
        else:
            print(f"El archivo {nombre_archivo} ya existe. No se regenerará.")

if __name__ == "__main__":
    generar_datos()