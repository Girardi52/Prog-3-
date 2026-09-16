package lista2.ex4;

import java.util.Scanner;

// Exercício 4: operações com métodos da classe String
public class AnalisadorTexto {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite uma frase: ");
        String frase = teclado.nextLine();

        String tratada = frase.trim();
        System.out.println("Sem espaços nas pontas: \"" + tratada + "\"");
        System.out.println("Quantidade de caracteres: " + tratada.length());
        System.out.println("Maiúsculas: " + tratada.toUpperCase());
        System.out.println("Substituição: " + tratada.replace("Java", "Linguagem Java"));

        // O índice 5 só existe se a frase tiver pelo menos 6 caracteres
        if (tratada.length() > 5) {
            System.out.println("Caractere no índice 5: " + tratada.charAt(5));
        } else {
            System.out.println("A frase não tem caractere no índice 5.");
        }
        teclado.close();
    }
}
