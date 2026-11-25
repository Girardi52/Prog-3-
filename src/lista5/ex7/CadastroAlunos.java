package lista5.ex7;

import java.util.Scanner;

// Exercício 7: cadastro de vários alunos com validação por exceções
public class CadastroAlunos {
    static int lerIdade(String texto) throws IllegalArgumentException {
        int idade;
        try {
            idade = Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("a idade precisa ser um número inteiro");
        }
        if (idade < 0) {
            throw new IllegalArgumentException("a idade não pode ser negativa");
        }
        return idade;
    }

    static double lerNota(String texto) throws IllegalArgumentException {
        double nota;
        try {
            nota = Double.parseDouble(texto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("a nota precisa ser um número");
        }
        if (!(nota >= 0 && nota <= 10)) {
            throw new IllegalArgumentException("a nota deve estar entre 0 e 10");
        }
        return nota;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int aceitos = 0;
        int rejeitados = 0;

        while (true) {
            System.out.print("Nome (ou 'fim' para encerrar): ");
            String nome = teclado.nextLine().trim();
            if (nome.equalsIgnoreCase("fim")) {
                break;
            }
            try {
                System.out.print("Idade: ");
                int idade = lerIdade(teclado.nextLine());
                System.out.print("Nota: ");
                double nota = lerNota(teclado.nextLine());

                aceitos++;
                System.out.println("Cadastro aceito: " + nome + ", " + idade + " anos, nota " + nota);
            } catch (IllegalArgumentException e) {
                rejeitados++;
                System.out.println("Cadastro rejeitado: " + e.getMessage());
            } finally {
                System.out.println("--- fim deste cadastro ---");
            }
        }
        System.out.println("Aceitos: " + aceitos);
        System.out.println("Rejeitados: " + rejeitados);
        teclado.close();
    }
}
