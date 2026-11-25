package lista5.ex2;

import java.util.Scanner;

// Exercício 2: converter String para int com try-catch-finally
public class ConversaoTexto {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        String texto = teclado.nextLine();
        try {
            int numero = Integer.parseInt(texto.trim());
            System.out.println("Número convertido: " + numero);
        } catch (NumberFormatException e) {
            // Letras e decimais (ex: abc, 3.5) caem aqui
            System.out.println("\"" + texto + "\" não é um número inteiro válido.");
        } finally {
            // Executa com ou sem erro
            System.out.println("Encerrando programa...");
            teclado.close();
        }
    }
}
