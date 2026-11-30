package _5Cadenas;

import java.util.Scanner;

public class Ejercicio09 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int contaroEspacios = 0;
        String frase = "Alicia tienes 35 años";

        String palabra = "";
        int posicion;

        boolean guardarPalabra = false;

        System.out.println(frase);
        System.out.print("Palabra en posición: ");
        posicion = Integer.parseInt(teclado.nextLine());

        for (int i = 0; i < frase.length(); i++) {

            if (frase.charAt(i) == ' '){
                contaroEspacios++;
            }

            if (frase.charAt(i) != ' ' && contaroEspacios==(posicion-1)){
                //Acumula letra a letra porque estoy en la posicion buscada

                palabra = palabra+frase.charAt(i);
            }
            System.out.println(" --->"+palabra);
        }
    }
}
