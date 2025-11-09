/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OracleAreaTriangulo;

import java.util.Scanner;

/**
 *
 * @author Ramir
 */
public class OracleAreaTriangulo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresa la base del triangulo: ");
        double base = sc.nextDouble();
        
        System.out.println("Ingresa la altura del triangulo: ");
        double altura = sc.nextDouble();
        
        double area = 0.5*base*altura;
        
        System.out.println("El área del triangulo es: " + area);
    }
}
