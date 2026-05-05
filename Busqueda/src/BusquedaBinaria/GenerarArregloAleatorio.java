/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusquedaBinaria;

import java.util.Random;

/**
 *
 * @author Cristian Lucio
 */
public class GenerarArregloAleatorio {
    public static int[] generarArreglo(int capacidad){
        Random aleatorio = new Random();
        int [] arreglo = new int[capacidad];
        for (int i = 0; i < capacidad; i++) {
            arreglo[i] = aleatorio.nextInt(10)+1;
        }
        return arreglo;
    }
}
