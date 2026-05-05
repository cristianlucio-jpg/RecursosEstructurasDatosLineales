/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class ImprimirArreglo {
    public static void imprimir(String mensaje, int [] arreglo){
        System.out.println(mensaje+"[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i]+ " ");
            if(i<arreglo.length-1){
                System.out.print(" , ");
            }
        }
        System.out.println("]\n");
    }
}

