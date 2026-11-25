package lista5.ex1;

import java.util.InputMismatchException;
import java.util.Scanner;

// Exercício 1: divisão com tratamento de divisão por zero (três pares de valores)
public class DivisaoSegura {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        for (int i = 1; i <= 3; i++) {
            System.out.println("Par " + i);
            try {
                System.out.print("Primeiro número: ");
                int a = teclado.nextInt();
                System.out.print("Segundo número: ");
                int b = teclado.nextInt();
                System.out.println("Resultado: " + (a / b)); // divisão inteira
            } catch (ArithmeticException e) {
                System.out.println("Não é possível dividir por zero.");
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números inteiros.");
                teclado.nextLine(); // descarta o texto inválido
            }
        }
        teclado.close();
    }
}
