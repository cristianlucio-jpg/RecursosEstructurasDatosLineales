/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class OrdenamientoBurbuja {
    public static void OrdenarBurbuja(int[] arreglo){
        boolean intercambio = true;
        while (intercambio){
            intercambio = false;
            for (int i = 0; i < arreglo.length-1; i++) {
                if (arreglo[i]>arreglo[i+1]) {
                    int temporal = arreglo[i];
                    arreglo[i] = arreglo[i+1];
                    arreglo[i+1] = temporal;
                    intercambio = true;
                }
            }
        }
    }
}
