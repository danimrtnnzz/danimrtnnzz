package _6Funciones.ExamenOtroCentro;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Dime un numero y lo buscaremos en la lista: ");
        int num = Integer.parseInt(teclado.nextLine());

        int[] lista = {1,2,3,4,5,6,7,8,9,0,1,2,3,4,5,6,7,8,9,0};

        int posi = busqueda(num, lista);

        if (posi == -1){
            System.out.println("El numero no se ha encontrado");
        }else{
            System.out.println("El numero esta en la posicion "+posi);
        }

        System.out.println();


    } //fin main

    public static int busqueda(int num, int[] lista){

        for (int i = 0; i < lista.length; i++) {

            if (num == lista[i]){
                return i;
            }

        }
        return -1;
    }
}
