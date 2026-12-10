/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

import java.util.Scanner;
import java.util.Locale;

/**
 *
 * @author reroes
 */
public class Ejemplo012 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String cadenaFinal = "";
        int suma = 0;

        System.out.println("Ciclo con incremente de contador de 5 en 5");

        for (int i = 0; i < 10; i += 5) {
             cadenaFinal = cadenaFinal + i + "\n";
             suma = suma + i;
        }

        System.out.println("Ciclo con incremente de contador de 3 en 3");

        for (int i = 0; i < 10; i += 3) {
            cadenaFinal = cadenaFinal + i + "\n";
            suma = suma + i;
        }
        System.out.println(cadenaFinal);
        System.out.println("La suma total es: " + suma);

    }

}
