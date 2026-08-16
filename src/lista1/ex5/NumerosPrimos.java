package lista1.ex5;

import java.util.Scanner;

// Exercício 5: números primos em um intervalo informado pelo usuário
public class NumerosPrimos {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Início do intervalo: ");
        int inicio = teclado.nextInt();
        System.out.print("Fim do intervalo: ");
        int fim = teclado.nextInt();

        // Se o usuário digitar invertido, troca os valores
        if (inicio > fim) {
            int temp = inicio;
            inicio = fim;
            fim = temp;
        }

        System.out.println("Primos entre " + inicio + " e " + fim + ":");
        int quantidade = 0;
        for (int i = inicio; i <= fim; i++) {
            if (ehPrimo(i)) {
                System.out.print(i + " ");
                quantidade++;
            }
        }
        System.out.println("\nQuantidade: " + quantidade);
        teclado.close();
    }

    static boolean ehPrimo(int numero) {
        if (numero < 2) {
            return false;
        }
        // Basta testar divisores até a raiz quadrada do número
        for (int d = 2; d <= Math.sqrt(numero); d++) {
            if (numero % d == 0) {
                return false;
            }
        }
        return true;
    }
}
