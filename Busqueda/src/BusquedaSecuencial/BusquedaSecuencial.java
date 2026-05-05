/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusquedaSecuencial;

/**
 *
 * @author Cristian Lucio
 */
public class BusquedaSecuencial {
    public int buscar(int[] arreglo, int datoBuscar){
            for(int i=0; i<arreglo.length; i++){
                if (arreglo[i] == datoBuscar) {
                    return i;
                }
            }
            return -1;
            
    }
}
