/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       int [] arreglo = {1,2,3,4,5,6,7,8};
       //imprimir el arreglo usando una función
       ImprimirArreglo.imprimir(arreglo);
       //función de suma de de elementos empleando DyV
       int resultado = DivideYConquistas.sumarArreglo(arreglo, 0, arreglo.length-1);
        System.out.println("El valor de la suma de los elementos del arreglo es: "+resultado);
    }
    
}
