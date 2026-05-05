/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario1
 */
public class SumaIterativa {
    public static int sumalibroIterativa(int [] libros){
        int suma = 0;
        for (int i = 0; i < libros.length; i++) {
           suma+=libros[i]; 
        }
        return suma;
    }
}
