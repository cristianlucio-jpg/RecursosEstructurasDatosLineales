/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cristian Lucio
 */
public class sumaRecursiva {
        public int sumaLibroRecursiva(int [] libros,int indice){
            if (indice == libros.length) {
                return 0;
            }
            return libros[indice]+sumaLibroRecursiva(libros, indice+1);
        }
    }

