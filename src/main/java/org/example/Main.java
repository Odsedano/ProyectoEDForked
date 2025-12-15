package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Variables para los operandos, la operación y el resultado
        int numero1;
        int numero2;
        int resultado = 0;
        char operacion;

        // Scanner para leer datos desde consola
        Scanner entrada = new Scanner(System.in);

        // Solicito el primer número
        System.out.print("Dame el primer número: ");
        numero1 = entrada.nextInt();

        // Solicito la operación (solo el primer carácter)
        System.out.print("Dame la operación (+, -, *, /): ");
        operacion = entrada.next().charAt(0);

        // Solicito el segundo número
        System.out.print("Dame el segundo número: ");
        numero2 = entrada.nextInt();

        // Decido qué operación realizar según el símbolo introducido
        switch (operacion) {
            case '+':
                resultado = numero1 + numero2;
                break;

            case '-':
                resultado = numero1 - numero2;
                break;

            case '*':
                resultado = numero1 * numero2;
                break;

            case '/':
                // Compruebo que no se intente dividir entre 0
                if (numero2 == 0) {
                    System.out.println("No se puede dividir entre 0.");
                    return; // Salgo del programa
                }
                resultado = numero1 / numero2;
                break;

            default:
                System.out.println("Operación no válida.");
                return;
        }

        // Muestro el resultado final
        System.out.println(numero1 + " " + operacion + " " + numero2 + " = " + resultado);

        // Cierro el Scanner
        entrada.close();
    }
}
