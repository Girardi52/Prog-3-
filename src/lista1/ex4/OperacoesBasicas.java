package lista1.ex4;

import java.util.Scanner;

// Exercício 4: uma das 4 operações entre duas variáveis, à escolha do usuário
public class OperacoesBasicas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Primeiro número: ");
        double a = lerNumero(teclado);
        System.out.print("Segundo número: ");
        double b = lerNumero(teclado);
        System.out.print("Operação (+, -, *, /): ");
        String operacao = teclado.nextLine().trim();

        switch (operacao) {
            case "+":
                System.out.println("Resultado: " + (a + b));
                break;
            case "-":
                System.out.println("Resultado: " + (a - b));
                break;
            case "*":
                System.out.println("Resultado: " + (a * b));
                break;
            case "/":
                if (b == 0) {
                    System.out.println("Não é possível dividir por zero.");
                } else {
                    System.out.println("Resultado: " + (a / b));
                }
                break;
            default:
                System.out.println("Operação inválida.");
        }
        teclado.close();
    }

    // Aceita vírgula ou ponto como separador decimal
    static double lerNumero(Scanner teclado) {
        return Double.parseDouble(teclado.nextLine().trim().replace(",", "."));
    }
}
