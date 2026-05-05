/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusquedaBinaria;

/**
 *
 * @author Cristian Lucio
 */
public class ImprimirArreglo {
    public static void imprimir(int[] arreglo){
        System.out.printf("%-10s", "indice");
        
        for (int i = 0; i < arreglo.length; i++) {
            System.out.printf("%-6d", i);
        }
        System.out.println();
        System.out.printf("%-10s","Valor");
        for (int valor :arreglo) {
            System.out.printf("%-6d", valor);
        }
        System.out.println();
    }
}
