package _5Cadenas;

import java.util.Scanner;

public class Ejercicio7_2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String frase = "No hay camino para la paz, la paz es el camino";
        String palabra;

        System.out.println("Frase --> " + frase);

        do {
            System.out.print("Dime palabra [INTRO para fin]: ");
            palabra = teclado.nextLine();

            if (!palabra.isEmpty()) {
                int contador = 0;
                String palabraActual = "";

                for (int i = 0; i < frase.length(); i++) {
                    char letra = frase.charAt(i);

                    if (Character.isLetter(letra)) {
                        palabraActual += letra;
                    } else {
                        if (palabraActual.equals(palabra)) {
                            contador++;
                        }
                        palabraActual = "";
                    }
                }

                // La última palabra puede quedar pendiente al terminar la frase.
                if (palabraActual.equals(palabra)) {
                    contador++;
                }

                System.out.println("La palabra \"" + palabra
                        + "\" aparece " + contador + " veces.");
            }
        } while (!palabra.isEmpty());

        System.out.println("FIN");
    }
}