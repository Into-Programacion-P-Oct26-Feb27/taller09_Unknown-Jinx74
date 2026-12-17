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
public class Ejercicio06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String[] tiposCafe = {"Café tradicional", "Café francés", "Café alemán"};
        double[] precios = {1.5, 2.1, 2.3};
        boolean bandera = true;
        int opcion;
        int tazas;
        double subtotal;
        double suma = 0;
        String cadenaAcumuladora = "El usuario ha comprado:\n\n";
        String salida;

        do {
            System.out.println("Selecciona un producto del menú:\n"
                    + "1 - " + tiposCafe[0] + ": $" + precios[0] + "\n"
                    + "2 - " + tiposCafe[1] + ": $" + precios[1] + "\n"
                    + "3 - " + tiposCafe[2] + ": $" + precios[2]);
            opcion = entrada.nextInt();

            if (opcion >= 1 && opcion <= 3) {
                // Restamos 1 porque los índices del arreglo van de 0 a 2
                int indice = opcion - 1;

                System.out.println("Ingrese el número de tazas de " + tiposCafe[indice] + ":");
                tazas = entrada.nextInt();

                subtotal = tazas * precios[indice];
                suma = suma + subtotal;

                cadenaAcumuladora = String.format("%s  %s (%d t), valor a cancelar $%.2f\n",
                        cadenaAcumuladora, tiposCafe[indice], tazas, subtotal);
            } else {
                System.out.println("Opción no válida. Intente nuevamente.");
            }

            entrada.nextLine(); // Limpieza del buffer
            System.out.println("¿Desea realizar otro pedido? (Escriba 'n' para salir, o cualquier otra tecla para continuar):");
            salida = entrada.nextLine();

            if (salida.equalsIgnoreCase("n")) {
                bandera = false;
            }

        } while (bandera);

        cadenaAcumuladora = String.format("%s\nTotal a pagar: $%.2f\n",
                cadenaAcumuladora, suma);

        System.out.println("\n" + cadenaAcumuladora);
    }

}
