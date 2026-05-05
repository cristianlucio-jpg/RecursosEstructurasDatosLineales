/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusquedaBinaria;

/**
 *
 * @author Cristian Lucio
 */
public class BusquedaDatoBinaria {
    public static int buscar(int[] arreglo, int datoBuscar){
        int izquierda = 0;
        int derecha = arreglo.length-1;
        while(izquierda<=derecha){
         int medio = izquierda+(derecha-izquierda)/2;
            if (arreglo[medio] == datoBuscar) {
                return medio;
            }
            if (arreglo[medio]<datoBuscar) {
                izquierda = medio+1;
            }else{
                derecha = medio -1 ;
            }
        }
        return -1;
    }
}
