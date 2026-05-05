/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusquedaBinaria;

/**
 *
 * @author Usuario1
 */
public class OrdenarDatos {
    public static void ordenar(int[] arreglo){
            for (int i = 1; i < arreglo.length; i++) {
                int clave = arreglo[i];
                int j = i-1;
                while(j>=0 && arreglo[i]>clave){
                    arreglo[j+1] = arreglo[j];
                    j--;
                }
                arreglo[j+1] = clave;
            }
    }
}
