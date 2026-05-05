/**
 *
 * @author Cristian Lucio
 */

public class DivideYConquistas {
    public static int sumarArreglo(int [] arreglo, int izquierda, int derecha ){
        if(izquierda == derecha){
            return arreglo [izquierda];
        }else{
        int mitad = (izquierda + derecha)/2;
            System.out.println("Inicio: "+izquierda);
            System.out.println("Mitad: "+mitad);
            System.out.println("final: "+derecha);
            
        int sumaIzquierda=sumarArreglo(arreglo, izquierda, mitad);
        int sumaDerecha = sumarArreglo(arreglo, mitad+1, derecha);
        
            System.out.println("suma por izquierda: "+sumaIzquierda);
            System.out.println("suma por derecha:  "+sumaDerecha);
        
        return sumaIzquierda+sumaDerecha;
        }
    }
}
