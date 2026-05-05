/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Usuario1
 */
public class NewMain {

    /**
     * @param main solución de suma de libros recursivo
     *
     */
    public static void main(String[] args) {
        int [] PaginaLibroSaga = {50, 100, 150, 70, 250};
        sumaRecursiva suma = new sumaRecursiva();
        int resultado = suma.sumaLibroRecursiva(PaginaLibroSaga,0);
        System.out.println("la suma recursiva "+resultado);
    }
    
}
