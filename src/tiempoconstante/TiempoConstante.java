/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiempoconstante;

/**
 *
 * @author Lenovo
 */
public class TiempoConstante {

    public static int obtenerElemento(int[] arreglo, int indice) {
        return arreglo[indice]; 
    }

    public static void main(String[] args) {
        int[] numeros = {10, 20, 30, 40, 50};
        int elemento = obtenerElemento(numeros, 2); 
        System.out.println("El elemento en la posición 2 es: " + elemento);
    }
}

