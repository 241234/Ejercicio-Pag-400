/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopagina400;

public class CalcularDivision {
    public static String division(double a, double b) {
        try {
            double resultado = a / b;
            return "Resultado: " + resultado;
        } catch (ArithmeticException e) {
            return "No se puede dividir entre 0";
        }
        
    }
}

    
