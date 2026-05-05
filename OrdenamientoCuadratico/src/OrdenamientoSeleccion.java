/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class OrdenamientoSeleccion {
    public static void seleccion (int [] arreglo){
        for (int i = 0; i < arreglo.length-1; i++) {
            int menor = i;
            for (int j = i+1; j < arreglo.length; j++) {
                if (arreglo[j]>arreglo[menor]) {
                   menor = j; 
                }
            }
            if (menor != i) {
            int temporal = arreglo[i];
            arreglo[i]=arreglo[menor];
            arreglo[menor] = temporal;
            }
        }
    }
}
