/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double[] numeros = new double[10];
        double suma = 0;
        double promedio;
        double diferencia;

        // 1. Solicitar los 10 números y acumular la suma
        for (int i = 0; i < numeros.length; i++) {
            System.out.printf("Ingrese el número %d: ", (i + 1));
            numeros[i] = entrada.nextDouble();
            suma = suma + numeros[i];
        }

        // 2. Calcular el promedio
        promedio = suma / numeros.length;

        // 3. Mostrar el promedio y la diferencia de cada número respecto a él
        System.out.printf("\nEl promedio numérico es: %.2f\n\n", promedio);
        for (int i = 0; i < numeros.length; i++) {
            diferencia = numeros[i] - promedio;
            System.out.printf("Número: %.2f | Diferencia respecto al promedio: %.2f\n",
                    numeros[i], diferencia);
        }
    }

}
