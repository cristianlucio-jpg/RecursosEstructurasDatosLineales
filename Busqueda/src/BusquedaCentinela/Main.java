/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package BusquedaCentinela;

import java.util.Arrays;
import java.util.Random;

/**
 *
 * @author Cristian Lucio
 */
public class Main {

    public static int comparaciones = 0;

    public static void medirCaso(String nombreCaso, int[] arreglo, int valorBuscar, BuscarCentinela buscador) {
        Runtime runtime = Runtime.getRuntime();
        long inicio = System.nanoTime();
        int indice = buscador.buscar(arreglo, valorBuscar);
        long fin = System.nanoTime();
        long memoriaUsada = runtime.totalMemory() - runtime.freeMemory();

        System.out.println(nombreCaso + ":");
        System.out.println("Valor buscado: " + valorBuscar);
        System.out.println("Tiempo: " + (fin - inicio) + " ns");
        System.out.println("Memoria usada: " + memoriaUsada + " bytes");
        System.out.println("Comparaciones: " + comparaciones);
        System.out.println("Resultado: " + (indice != -1 ? "Encontrado en posición " + indice : "No encontrado"));
        System.out.println();
    }

    public static void main(String[] args) {
        Random random = new Random();

        // Generar un arreglo aleatorio de tamaño 20 con valores entre 1 y 100
        int[] arregloDatos = new int[20];
        for (int i = 0; i < arregloDatos.length; i++) {
            arregloDatos[i] = random.nextInt(100) + 1;
        }

        System.out.println("Arreglo de datos para buscar " + Arrays.toString(arregloDatos));

        // Generar automáticamente un número aleatorio para buscar
        int datoBuscar = arregloDatos[random.nextInt(arregloDatos.length)];
        System.out.println("Número a buscar (aleatorio): " + datoBuscar);

        BuscarCentinela buscador = new BuscarCentinela();

        medirCaso("Mejor caso", arregloDatos, datoBuscar, buscador);
        medirCaso("Promedio caso", arregloDatos, datoBuscar, buscador);
        medirCaso("Peor caso", arregloDatos, -999, buscador);
    }
}





