/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class main {
    public static void main(String[] args){
        //--valores de N para probar el algoritmo--
        int[] numeroProbar = {10, 100, 1000, 10000, 100000, 1000000, 10000000};
        System.out.println(" Comparamos los recorridos en nanosegundos de cada interaccion:\n");
        System.out.printf("%-12s %-25s %-20s\n", "N", "Bucle", "Formula", "Suma");
        
        for (int numeros: numeroProbar) {
            long tiempoIniciBucle, tiempoFinalBucle, duracionBucle;
            long resultadoBucle;
            long tiempoInicioFormula, tiempoFinFormula, duracionFormula;
            long resultadoFormula;
            
            //mido el tiempo en nanosegundos de cada valor a probar
            tiempoIniciBucle = System.nanoTime();
            resultadoBucle = CalculadorSuma.sumaBucle(numeros);
            tiempoFinalBucle = System.nanoTime();
            duracionBucle = (tiempoFinalBucle-tiempoIniciBucle);
            
            //mido el tiempo en nanosegundos con formula de Gaus
            tiempoInicioFormula = System.nanoTime();
            resultadoFormula = CalculadorSuma.sumaConFormula(numeros);
            tiempoFinFormula = System.nanoTime();
            duracionFormula = (tiempoFinFormula-tiempoInicioFormula);
            
            System.out.printf("%-12s %-25s %-20s\n", numeros, duracionBucle, duracionFormula, resultadoBucle);
        }
    }
}

