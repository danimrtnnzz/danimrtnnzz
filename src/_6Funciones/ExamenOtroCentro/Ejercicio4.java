package _6Funciones.ExamenOtroCentro;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Dime un numero del 1-10, para generar un array " +
                "bidimensional: ");

        int n = Integer.parseInt(teclado.nextLine());

        int[][] matriz= matriz_aleatorio(n);
        //Imprimir la matriz

        imprimirMatriz(matriz);

    } //fin main

    public static int[][] matriz_aleatorio( int n){
        Random random = new Random();
        int num;

        final int RANGO_INFERIOR = 1;
        final int RANGO_SUPERIOR = 1000;

        int matriz[][] = new int[n][n];

        if (n<1 || n>10){
            System.out.println("ERROR: los valores son incorrectos.");
            return matriz;
        }else {
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {

                    //Generar un numero aleatorio sin repetirse.
                    do {
                        num = random.nextInt(RANGO_INFERIOR,
                                RANGO_SUPERIOR);
                    }while (numRepetidos(matriz,num));

                    matriz[i][j] = num;
                }
            }
        }
            return matriz;
    } // fin metodo

    public static void imprimirMatriz(int[][] matriz){

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%5d", matriz[i][j]);
            }

            System.out.println();
        }
    } // fin metodo

    public static boolean numRepetidos(int[][] matriz, int num){
        //este metodo me dice si el numero n esta repetido.

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                if (matriz[i][j]==num) {
                    return true;
                }
            }
        }
        return false;
    } //fin metodo
}
