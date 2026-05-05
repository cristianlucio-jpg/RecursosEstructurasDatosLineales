/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class ConquistarArreglo {
    public static void merge(int [] arreglo, int inicio, int mitad, int fin){
        int valorIzquierda = mitad - inicio+1;
        int valorDerecha = fin - mitad;
        
        int [] izquierdaArreglo = new int[valorIzquierda];
        int [] derechaArreglo = new int [valorDerecha];
        
        for (int i = 0; i < valorIzquierda; i++) {
            izquierdaArreglo[i] = arreglo [inicio+i];
        }
        
        for (int j = 0; j < valorDerecha; j++) {
            derechaArreglo[j] = arreglo[mitad+j+1];
        }
        
        int i = 0;
        int j = 0;
        int k = inicio;
        
        while(i<valorIzquierda && j<valorDerecha){
            if (izquierdaArreglo[i] <= derechaArreglo[j]) {
                arreglo[k] = izquierdaArreglo[i
                        ];
                i++;

            }else{
                arreglo[k] = derechaArreglo[j];
                j++;
            }
            k++;
        }
        while(i<valorIzquierda){
            arreglo[k] = izquierdaArreglo[i];
            i++;
            k++;
        }
        while(j<valorDerecha){
            arreglo[i] = derechaArreglo[j];
            j++;
            k++;
        }
    }
}
