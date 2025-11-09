/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProblemaOracle;

import java.util.Scanner;

/**
 *
 * @author Ramir
 */
public class OracleProblema {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de personas que van al viaje: ");
        int personas = sc.nextInt();

        int capacidadBus = 45;

        int buses = personas / capacidadBus;
        int PersonasEnFurgonetas = personas % capacidadBus;

        System.out.println("Número de autobuses necesarios: " + buses);
        System.out.println("Personas que irán en furgonetas: " + PersonasEnFurgonetas);
    }
}
