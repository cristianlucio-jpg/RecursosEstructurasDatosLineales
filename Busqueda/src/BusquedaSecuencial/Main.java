/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package BusquedaSecuencial;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Cristan Lucio
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Construir un conjunto de datosdesordenados
        int [] arregloDatos = {2,4,5,63,2,3,46,75,4,1,9};
        System.out.println("Arreglo de datos para buscar"+Arrays.toString(arregloDatos));
        //aplico método de busqueda secuencial
        
        Scanner escribir = new Scanner(System.in);
        System.out.println("Número a buscar: ");
        int datoBuscar = escribir.nextInt();
        
        // funcion de busqueda secuencial
        BusquedaSecuencial buscador = new BusquedaSecuencial();
        int indice = buscador.buscar(arregloDatos, datoBuscar);
        
        if (indice != -1) {
            System.out.println("El número se encuentra en el indice: "+indice);
        }else{
            System.out.println("El número no se encuentra en el arreglo");
        }
    }
}
