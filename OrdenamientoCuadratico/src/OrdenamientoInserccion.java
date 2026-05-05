/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class OrdenamientoInserccion {
    public static void inserccionDirecta(int [] arreglo){
        for (int i = 1; i < arreglo.length; i++) {
            int valor = arreglo[i];
            int j= i - 1; 
            while(j>=0 && arreglo[j]>valor){
                arreglo[j+1] = arreglo[j];
                j--;
            }
            arreglo[j+1] = valor;
        }
    }
}
