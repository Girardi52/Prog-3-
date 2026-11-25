package lista5.ex4;

import java.util.Scanner;

// Exercício 4: acesso a posições inexistentes de um vetor
public class ConsultaVetor {
    public static void main(String[] args) {
        String[] nomes = { "Ana", "Bruno", "Carla", "Diego", "Elisa" };
        Scanner teclado = new Scanner(System.in);

        while (true) {
            System.out.print("Índice (0 a 4) ou 'sair': ");
            String texto = teclado.nextLine().trim();
            if (texto.equalsIgnoreCase("sair")) {
                break;
            }
            try {
                int indice = Integer.parseInt(texto);
                System.out.println("Nome: " + nomes[indice]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Essa posição não existe no vetor.");
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro.");
            }
        }
        System.out.println("Programa encerrado.");
        teclado.close();
    }
}
