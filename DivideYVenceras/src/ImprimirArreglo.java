/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class ImprimirArreglo {
    public static void imprimir(int [] arreglo){
        System.out.print("[");
        for (int indice: arreglo) {
            System.out.print(" | "+indice);
        }
        System.out.print(" ]/n");
    }
}
