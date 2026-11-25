package lista5.ex6;

import java.util.Scanner;

// Exercício 6: registro de produto com tratamento de erros
public class RegistroProduto {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        try {
            System.out.print("Descrição: ");
            String descricao = teclado.nextLine();
            System.out.print("Preço: ");
            double preco = Double.parseDouble(teclado.nextLine().trim().replace(",", "."));
            System.out.print("Quantidade: ");
            int quantidade = Integer.parseInt(teclado.nextLine().trim());

            if (preco < 0 || quantidade < 0) {
                throw new IllegalArgumentException("Preço e quantidade não podem ser negativos.");
            }
            System.out.printf("Valor total do estoque de %s: R$ %.2f%n", descricao, preco * quantidade);
        } catch (NumberFormatException e) {
            // Vem antes porque NumberFormatException é filha de IllegalArgumentException
            System.out.println("Erro: preço e quantidade precisam ser números.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("Registro encerrado.");
            teclado.close();
        }
    }
}
