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
        boolean salir = true;
        double cafeTrad = 0;
        double cafeFran = 0;
        double cafeAle = 0;
        double suma = 0;
        do {
            System.out.println("Selecciona un producto del menú:\n"
                    + "1 - cafe tradicional: $1.5\n"
                    + "2 - cafe francés: $2.1\n"
                    + "3 - cafe alemán: $2.3\n");
            int 
            
            
            
            suma = cafeTrad + cafeFran + cafeAle;
        } while (salir = true);

    }

}
