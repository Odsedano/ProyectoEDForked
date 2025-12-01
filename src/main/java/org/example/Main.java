package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Declaro las variables
        int numero1 = 0;
        char operacion;
        int numero2 = 0;
        int resultado = 0;

        Scanner entrada = new Scanner(System.in);

        //Pido los números y la operación
        System.out.println("Dame el primer número:");
        numero1 = entrada.nextInt();

        System.out.println("Dame la operación");
        operacion = entrada.next().charAt(0);

        System.out.println("Dame el segundo número:");
        numero2 = entrada.nextInt();

        //Realizo la operación según el símbolo ingresado
        if (operacion == '+') {
            resultado = numero1 + numero2;
            System.out.println(numero1 + " + " + numero2 + " = " + resultado);
        } else if (operacion == '-') {
            resultado = numero1 - numero2;
            System.out.println(numero1 + " - " + numero2 + " = " + resultado);
        } else if (operacion == '*') {
            resultado = numero1 * numero2;
            System.out.println(numero1 + " * " + numero2 + " = " + resultado);
        } else if (operacion == '/') {
            if (numero2 != 0) {
                resultado = numero1 / numero2;
                System.out.println(numero1 + " / " + numero2 + " = " + resultado);
            } else {
                System.out.println("No se puede dividir entre 0.");
            }
        } else {
            System.out.println("Operación no válida.");
        }
    }
}