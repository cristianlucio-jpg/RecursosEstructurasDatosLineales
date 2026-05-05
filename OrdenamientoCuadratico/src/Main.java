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
        // Crear un arreglo con elementos aleatorios 100
        int [] datos = ArregloAleatorio.aleatorio(100);
        //imprimir elementos aleatorios
        System.out.println("Arreglo de elementos aleatorios de 500 datos");
        ImprimirArreglo.imprimir("Arreglo desordenado",datos);
        //ordenar datos aleatorios ascendentes con metodo burbuja
        OrdenamientoBurbuja.OrdenarBurbuja(datos);
        //imprimir arreglo ordenado
        ImprimirArreglo.imprimir("Arreglo ordenado Burbuja", datos);
        //ordenar los datos aleatorios con cocktail sort o burbuja bidireccional
        OrdenamientoCocktail.Cocktail(datos);
        //Imprimir arreglo ordenado
        ImprimirArreglo.imprimir("Arreglo ordenado Codktail", datos);
        //ordenar datos aleatorios empleando método de selección 
        OrdenamientoSeleccion.seleccion(datos);
        //imprimir arreglo ordenado
        ImprimirArreglo.imprimir("Arreglo ordenado Seleccion", datos);
        //ordenar empleando el método de inserccion directa
        OrdenamientoInserccion.inserccionDirecta(datos);
        //imprimir arreglo ordenado
        ImprimirArreglo.imprimir("Arreglo ordenado insercción", datos);
        
        OrdenamientoShell.shell(datos);
        ImprimirArreglo.imprimir("Arreglo ordenado Shell", datos);
    }
    
}
