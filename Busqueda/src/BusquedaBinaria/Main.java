/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package BusquedaBinaria;

import java.util.Scanner;

/**
 *
 * @author Cristian Lucio
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // arreglo aleatorio de elementos de 1-10
        int [] arreglo = GenerarArregloAleatorio.generarArreglo(10);
        //imprimir los datos y su posicion
        ImprimirArreglo.imprimir(arreglo);
        //ordenar el arreglo desordenado
        OrdenarDatos.ordenar(arreglo);
        System.out.println("Datos ordenados");
        //imprimir los datos ordenados
        ImprimirArreglo.imprimir(arreglo);
        //buscar el elemento empleando busqueda binaria
        //aplico método de busqueda centinela
        Scanner escribir = new Scanner(System.in);
        System.out.println("Numero a buscar: ");
        int datoBuscar = escribir.nextInt();
        int indice = BusquedaDatoBinaria.buscar(arreglo, datoBuscar);
        
        if (indice != -1) {
            System.out.println("El valor se encuentra en la posición "+indice);
        }else{
            System.out.println("El valor no se encuentra en el arrreglo");         
         }
        /*busqueda exponencial
            10 50 30 40 60 80
        1. ordenar 
            10 30 40 50 60 80
        2. indice crecer expecialmente i*2
            valor a buscar = 70
        */
        
     }
        
 }
    

