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
        System.out.println(mensaje);
        System.out.println(" Indice | valor ");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.printf("%6d %5d%n", i, arreglo[i]);
        }
    }
}
