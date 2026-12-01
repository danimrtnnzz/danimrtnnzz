package _6Funciones.ExamenOtroCentro;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int num;
        int pruebas;
        System.out.print("Dime el numero de atletas: ");
        num = Integer.parseInt(teclado.nextLine());
        System.out.print("Dime el numero de pruebas: ");
        pruebas = Integer.parseInt(teclado.nextLine());

        competicion_atletismo(num,pruebas);
    }

    public static void competicion_atletismo(int num, int pruebas) {
        if (num <= 0 || pruebas <= 0) {
            System.out.println("Debe haber al menos un atleta y una prueba.");
            return;
        }

        Random random = new Random();
        double[][] marcas = new double[num][pruebas];

        for (int i = 0; i < num; i++) {
            for (int j = 0; j < pruebas; j++){
                marcas[i][j] = random.nextDouble(10, 61);
            }
        }
        imprimirMatriz(marcas);

        //Calcular el mejor lanzamineto y numero de atleta
        //Calcula el peor lanzamiento y el numero de atleta
        //Calcula la media
        double max = marcas[0][0];
        double min = marcas[0][0];
        int posi_max = -1;
        int posi_min = -1;
        double media;
        double suma = 0;
        for (int i = 0; i < num; i++) {
            for (int j = 0; j < pruebas; j++) {
                if (marcas[i][j] > max){
                    max = marcas[i][j];
                    posi_max = i;
                }
                if (marcas[i][j] < min){
                    min = marcas[i][j];
                    posi_min = i;
                }
                suma = suma * marcas[i][j];
            }
        }
        media = suma/(num*pruebas);

        System.out.printf("Max lanzamiento: %f (atleta %d)\n",max,posi_max);
        System.out.printf("Min lanzamiento: %f (atleta %d)\n",min,posi_min);
        System.out.printf("Media lanzamientos: %f)",media);
    }

    public static void imprimirMatriz(double[][] matriz){

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("| %5.2f", matriz[i][j]);
            }

            System.out.println();
        }
    } // fin metodo
}