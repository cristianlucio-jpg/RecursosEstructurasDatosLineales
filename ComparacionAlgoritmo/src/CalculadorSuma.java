public class CalculadorSuma{
 /*
*@param numero
    Se realiza la suma de numeros hasta n, usando un ciclo desde 1 hasta numero
@return suma
*/

    //big O(n)
    public static long sumaBucle(int numero){
        long suma = 0;
        for (int i = 1; i <= numero; i++) {
            suma+=i;
        }
        return suma;
    }
    /**
     *
     * @author Cristian Lucio
     */

     /*
    * @param numero El número hasta N que debe sumar 
    *Calcula la suma usando la formula matematica de Gaus
    *formula = n*(n+1)/2
    *Big O (log n)
    * @return 0 si en menor a 1, en caso contrario sumar 1 hasta N
    */

    public static long sumaConFormula(int numero){
                if (numero<1) {
               return 0;
            }
            long sumaFormula = numero;
            return sumaFormula *(sumaFormula+1)/2;
    }
}



