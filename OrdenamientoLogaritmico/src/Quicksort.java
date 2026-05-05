/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class Quicksort {
    public static void dividirQuick(int [] arreglo, int izquierdo, int derecho){
        if(izquierdo<derecho){
            // necesito una funcion indice de particion donde debo dejar el pivote
            int indiceParticion = ParticionArreglo.particion(arreglo, izquierdo, derecho);
            dividirQuick(arreglo, izquierdo, indiceParticion);
            dividirQuick(arreglo, indiceParticion+1, derecho);
      }
   }
}
