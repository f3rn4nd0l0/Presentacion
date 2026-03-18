/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Springdemo;

/**
 *
 * @author ferlo
 */
public class HeapSort {
    
       // Función que convierte un subárbol en un MAX-HEAP
    // arr: arreglo a ordenar
    // n: tamaño del heap
    // i: índice de la raíz del subárbol
    static void heapify(int[] arr, int n, int i) {

        // se usa que i es el mayor
        int largest = i;

        // Índice del hijo izquierdo
        int l = 2 * i + 1;

        // Índice del hijo derecho
        int r = 2 * i + 2;

        // Si el hijo izquierdo existe y es mayor que la raíz
        if (l < n && arr[l] > arr[largest])
            largest = l;

        // Si el hijo derecho existe y es mayor que el mayor actual
        if (r < n && arr[r] > arr[largest])
            largest = r;

        // Si el mayor ya no es la raíz
        if (largest != i) {

            // Se intercambia la raíz con el mayor de los hijos
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            // Llamada recursiva para asegurar que el subárbol afectado siga cumpliendo la propiedad de heap
            heapify(arr, n, largest);
        }
    }

    // Función principal que implementa Heap Sort
    static void heapSort(int[] arr) {

        int n = arr.length;

         //Max-heap
        // Empezar desde el último nodo que no es hoja
        // y hacia la raíz
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);

        // 2️⃣ Extraer elementos del heap uno por uno
        for (int i = n - 1; i > 0; i--) {

            // Intercambiar la raíz (máximo)
            // con el último elemento del heap
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // Se llama el heapify sobre el heap reducido
            // (ya no se incluye el elemento ordenado)
            heapify(arr, i, 0);
        }
    }
    
}
