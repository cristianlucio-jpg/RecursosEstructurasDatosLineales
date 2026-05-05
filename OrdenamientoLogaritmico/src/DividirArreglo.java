/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class DividirArreglo {
    public static void dividir(int [] arreglo, int inicio, int fin){
        if (inicio<fin) {
            int mitad = (inicio+fin)/2;
            
            dividir(arreglo, inicio, mitad);
            dividir(arreglo, mitad+1, fin);
            
            //un metodo que ordene y conquiste la solución
            ConquistarArreglo.merge(arreglo, inicio, mitad, fin);
        }
    }
}
