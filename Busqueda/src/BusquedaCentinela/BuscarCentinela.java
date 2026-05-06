/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusquedaCentinela;

/**
 *
 * @author Cristian Lucio
 */
public class BuscarCentinela {
    public int buscar(int [] arreglo, int valorBuscar){
        int capacidad = arreglo.length;
        int ultimo = arreglo[capacidad-1];
        arreglo[capacidad-1] = valorBuscar;

        int i=0;
        int comparaciones = 0;
        while(arreglo[i] != valorBuscar){
            i++;
            comparaciones++;
        }

        arreglo[capacidad-1] = ultimo;
        Main.comparaciones = comparaciones; // guardar comparaciones en Main

        if (i<capacidad-1 || ultimo == valorBuscar) {
            return i;
        }else{
            return -1;
        }
    }
}


