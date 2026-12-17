/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete01;

import java.util.Scanner;
import java.util.Locale;

/**
 *
 * @author reroes
 */
public class Ejercicio {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        int repetir;
        String modelo;
        char inicial;
        String cadenaFinal = "";
        System.out.println("Ingrese la cantidad de marcas");
        repetir = entrada.nextInt();
        entrada.nextLine();
        String[] vehiculos = new String[repetir];

        for (int i = 0; i < vehiculos.length; i++) {
            System.out.println("Ingrese la marca");
            modelo = entrada.nextLine();
            inicial = modelo.charAt(0);
            String inicial2 = String.valueOf(inicial); // paso el char a String
            if (!inicial2.equals("A") && !inicial2.equals("C") && !inicial2.equals("T")
                    && !inicial2.equals("a") && !inicial2.equals("c") && !inicial2.equals("t")) {
                vehiculos[i] = modelo;
                cadenaFinal = String.format("%sModelo del vehiculo %d: %s\n", 
                        cadenaFinal, i+1, modelo);
            } else {
                System.out.println("Marca no permitida");
                i--;
            }
        }
        System.out.println(cadenaFinal);
    }
}
