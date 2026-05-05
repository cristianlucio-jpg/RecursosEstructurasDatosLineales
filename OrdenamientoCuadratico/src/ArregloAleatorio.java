
import java.util.Random;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class ArregloAleatorio {
    private static final Random ALEATORIO = new Random();
    private ArregloAleatorio(){
        
    }
    public static int[] aleatorio(int tamanio){
        int [] arreglo = new int [tamanio];
        for(int i=0; i<tamanio; i++){
            arreglo[i] = ALEATORIO.nextInt(100)+1;
        }
        return arreglo;
    }
}
