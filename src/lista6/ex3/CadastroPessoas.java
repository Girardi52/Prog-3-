package lista6.ex3;

import java.util.HashMap;
import java.util.Scanner;

// Exercício 3: nomes e idades em um HashMap
public class CadastroPessoas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        HashMap<String, Integer> pessoas = new HashMap<>();

        // Repete até ter cinco pessoas (nome repetido só atualiza a idade)
        while (pessoas.size() < 5) {
            System.out.print("Nome: ");
            String nome = teclado.nextLine().trim();
            System.out.print("Idade: ");
            try {
                pessoas.put(nome, Integer.parseInt(teclado.nextLine().trim()));
            } catch (NumberFormatException e) {
                System.out.println("Idade inválida, cadastre de novo.");
            }
        }

        System.out.print("Nome para consultar: ");
        String consulta = teclado.nextLine().trim();
        if (pessoas.containsKey(consulta)) {
            System.out.println(consulta + " tem " + pessoas.get(consulta) + " anos.");
        } else {
            System.out.println(consulta + " não está no cadastro.");
        }

        System.out.print("Nome para remover: ");
        String remover = teclado.nextLine().trim();
        if (pessoas.containsKey(remover)) {
            pessoas.remove(remover);
            System.out.println(remover + " foi removido(a).");
        } else {
            System.out.println(remover + " não está no cadastro.");
        }
        System.out.println("Cadastro atualizado: " + pessoas);
        teclado.close();
    }
}
