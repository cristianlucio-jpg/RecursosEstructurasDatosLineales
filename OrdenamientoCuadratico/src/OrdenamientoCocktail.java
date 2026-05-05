/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class OrdenamientoCocktail {
    public static void Cocktail(int [] arreglo){
        int derecha = arreglo.length-1;
        int izquierda = 0;
        
        while(izquierda<derecha){
            for (int i = izquierda; i < derecha; i++) {
                if(arreglo[i]>arreglo[i+1]){
                    intercambiar(arreglo, i, i+1);
                }
            }
         derecha--;
        }
        
        for(int i=derecha; i<izquierda;i--){
            if(arreglo[i]<arreglo[i-1]){
                intercambiar(arreglo,i,i-1);
            }
        }
        izquierda++;
      
        }
     private static void intercambiar (int[] arreglo, int i, int j){
            int temporal = arreglo[i];
           arreglo[i] = arreglo[j];
           arreglo[j] = temporal;
    }
 }

