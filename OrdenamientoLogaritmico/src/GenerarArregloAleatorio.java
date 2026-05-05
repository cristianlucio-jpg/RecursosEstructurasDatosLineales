
import java.util.Random;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class GenerarArregloAleatorio {
    private static final Random ALEATORIO = new Random ();
    public static int [] arregloAleatorio (int capacidad){
        int[] datos = new int [capacidad];
        for (int i = 0; i <capacidad; i++) {
         datos[i] = ALEATORIO.nextInt(100)+1;
        }
        return datos;
    }
}
