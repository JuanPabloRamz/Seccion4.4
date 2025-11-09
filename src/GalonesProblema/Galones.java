package GalonesProblema;


import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ramir
 */
public class Galones {
     public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
// declare variables 

// add your calculation here 
System.out.println("Ingresa los galones que deseas convertir a litros: ");
double gallons = in.nextDouble();

double liters = gallons * 3.785;


//output the result to user 
System.out.println(gallons+" gallons equals "+liters+" liters"); 


    }
}
