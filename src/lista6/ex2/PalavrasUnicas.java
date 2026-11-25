package lista6.ex2;

import java.util.HashSet;
import java.util.Scanner;

// Exercício 2: palavras sem repetição com HashSet
public class PalavrasUnicas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        HashSet<String> palavras = new HashSet<>();

        while (true) {
            System.out.print("Palavra (ou 'fim'): ");
            String palavra = teclado.nextLine().trim();
            if (palavra.equalsIgnoreCase("fim")) {
                break;
            }
            palavras.add(palavra); // se já existir, o HashSet ignora
        }

        System.out.println("Palavras únicas:");
        for (String p : palavras) { // o HashSet não garante a ordem
            System.out.println("- " + p);
        }
        if (palavras.contains("Java")) {
            System.out.println("A palavra \"Java\" foi digitada.");
        } else {
            System.out.println("A palavra \"Java\" não foi digitada.");
        }
        System.out.println("Quantidade de palavras distintas: " + palavras.size());
        teclado.close();
    }
}
