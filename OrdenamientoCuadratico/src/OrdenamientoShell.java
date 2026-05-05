/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class OrdenamientoShell {
    public static void shell(int[] arreglo){
        int longitud = arreglo.length;
        //Bucle que controla el salto, comenzando en n/2 y reduciendo a la mitad en cada salto
        //salto = salto /2
        for (int salto = longitud/2; salto > 0; salto/=2) {
            //Recorre el arreglo desde el indice "salto" hasta el final
            for (int i = salto; i < longitud; i++) {
                int valorTemporal = arreglo[i];
                int j;
                //Compara y mueve elementos separados por "salto" si estan desordenados
                for (j = i; j >= salto && arreglo[j-salto]>valorTemporal; j-=salto) {
                   arreglo[j] = arreglo[j-salto]; //Mueve el elemento mayor hacia 
                }
                
                //  Coloca el valor temporal en su posicion correcta
                arreglo[j] = valorTemporal;
            }
        }
    }
}
