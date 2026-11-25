package lista6.ex1;

import java.util.ArrayList;
import java.util.Scanner;

// Exercício 1: ArrayList com 10 números inteiros
public class ListaNumeros {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + ": ");
            numeros.add(teclado.nextInt());
        }

        int soma = 0;
        System.out.println("Números cadastrados:");
        for (int n : numeros) {
            System.out.print(n + " ");
            soma += n;
        }
        System.out.println("\nSoma: " + soma);
        System.out.println("Média: " + (double) soma / numeros.size());

        numeros.removeIf(n -> n % 2 == 0); // remove os pares
        System.out.println("Lista sem os pares: " + numeros);
        teclado.close();
    }
}
