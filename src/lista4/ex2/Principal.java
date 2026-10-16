package lista4.ex2;

import java.util.Scanner;

// Exercício 2: funcionários com classe abstrata
public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Comissão do funcionário comissionado (R$): ");
        double comissao = Double.parseDouble(teclado.nextLine().trim().replace(",", "."));

        // Referências do tipo Funcionario apontando para as subclasses
        Funcionario clt = new FuncionarioCLT("Ana", "F001", 3000);
        Funcionario comissionado = new FuncionarioComissionado("Bruno", "F002", 2000, comissao);

        clt.exibir();
        comissionado.exibir();
        teclado.close();
    }
}
