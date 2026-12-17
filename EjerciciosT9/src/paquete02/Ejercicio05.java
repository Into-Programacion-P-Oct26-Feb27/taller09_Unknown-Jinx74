/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Scanner;
import java.util.Locale;

/**
 *
 * @author reroes
 */
public class Ejercicio05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes"};
        int[] ventas = new int[5];
        String cadenaFinal = "";

        for (int i = 0; i < ventas.length; i++) {
            System.out.printf("Ingrese las ventas del %s\n", dias[i]);
            ventas[i] = entrada.nextInt();
            cadenaFinal = String.format("%s- %s $%d\n", cadenaFinal, dias[i],
                    ventas[i]);
        }
        System.out.println(cadenaFinal);
    }

}
