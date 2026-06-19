package Excepciones;

import java.util.*;

/**
 * Esta clase permite realizar cálculos: logaritmo y raíz cuadrada.
 */
public class CalculosNumericos {

    static void calcularLogaritmoNeperiano(double valor) {
        try {
            if (valor < 0) {
                throw new ArithmeticException("El valor debe ser un número positivo");
            }
            double resultado = Math.log(valor);
            System.out.println("Resultado logaritmo = " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("El valor debe ser un número positivo para calcular el logaritmo");
        } catch (InputMismatchException e) {
            System.out.println("El valor debe ser numérico para calcular el logaritmo");
        }
    }

    static void calcularRaizCuadrada(double valor) {
        try {
            if (valor < 0) {
                throw new ArithmeticException("El valor debe ser un número positivo");
            }
            double resultado = Math.sqrt(valor);
            System.out.println("Resultado raíz = " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("El valor debe ser un número positivo para calcular la raíz cuadrada");
        } catch (InputMismatchException e) {
            System.out.println("El valor debe ser numérico para calcular la raíz cuadrada");
        }
    }

    public static void main(String args[]) {
        System.out.print("Valor numérico = ");
        Scanner teclado = new Scanner(System.in);
        
        try {
            double valor = teclado.nextDouble();
            calcularLogaritmoNeperiano(valor);
            calcularRaizCuadrada(valor);
        } catch (InputMismatchException e) {
            System.out.println("Error: Debes ingresar un número válido.");
        }
    }
}