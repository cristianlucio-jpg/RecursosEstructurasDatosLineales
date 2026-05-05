/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       // crear un arreglo con datos aleatorios hasta 10 elementos
       int arreglo [] = GenerarArregloAleatorio.arregloAleatorio(10);
       //imprimir el arreglo desordenado
       ImprimirArreglo.imprimir("Arreglo Desordenado", arreglo);
       //Ordenar el arreglo desordenado empleando MergeSort
       DividirArreglo.dividir(arreglo, 0, arreglo.length-1);
       //imprimir el arreglo Ordenado
       ImprimirArreglo.imprimir("Arreglo ordenado", arreglo);
       //Ordena el arreglo desordenado empleando Quicksort
       Quicksort.dividirQuick(arreglo, 0, arreglo.length-1);
       //imprimir el arreglo ordenado
       ImprimirArreglo.imprimir("Ordenamiento con QuickSort", arreglo);
    }
    
}

