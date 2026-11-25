package lista6.ex6;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Exercício 6: controle de estoque com HashMap e menu
public class ControleEstoque {
    static HashMap<String, Integer> estoque = new HashMap<>();
    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        String opcao;
        do {
            System.out.println("\n1-Cadastrar 2-Consultar 3-Atualizar 4-Remover 5-Exibir todos 0-Sair");
            System.out.print("Opção: ");
            opcao = teclado.nextLine().trim();
            switch (opcao) {
                case "1":
                    cadastrar();
                    break;
                case "2":
                    consultar();
                    break;
                case "3":
                    atualizar();
                    break;
                case "4":
                    remover();
                    break;
                case "5":
                    exibirTodos();
                    break;
                case "0":
                    System.out.println("Encerrando.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (!opcao.equals("0"));
    }

    static String lerProduto() {
        System.out.print("Produto: ");
        return teclado.nextLine().trim();
    }

    // Repete até o usuário digitar um inteiro que não seja negativo
    static int lerQuantidade() {
        while (true) {
            System.out.print("Quantidade: ");
            try {
                int quantidade = Integer.parseInt(teclado.nextLine().trim());
                if (quantidade >= 0) {
                    return quantidade;
                }
            } catch (NumberFormatException e) {
                // cai na mensagem abaixo
            }
            System.out.println("Quantidade inválida.");
        }
    }

    static void cadastrar() {
        String produto = lerProduto();
        if (estoque.containsKey(produto)) {
            System.out.println("Produto já cadastrado, use Atualizar.");
            return;
        }
        estoque.put(produto, lerQuantidade());
        System.out.println("Produto cadastrado.");
    }

    static void consultar() {
        String produto = lerProduto();
        if (estoque.containsKey(produto)) {
            System.out.println("Quantidade de " + produto + ": " + estoque.get(produto));
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    static void atualizar() {
        String produto = lerProduto();
        if (!estoque.containsKey(produto)) {
            System.out.println("Produto não encontrado.");
            return;
        }
        estoque.put(produto, lerQuantidade()); // put() na mesma chave troca o valor
        System.out.println("Quantidade atualizada.");
    }

    static void remover() {
        String produto = lerProduto();
        if (estoque.remove(produto) == null) { // null: a chave não existia
            System.out.println("Produto não encontrado.");
        } else {
            System.out.println("Produto removido.");
        }
    }

    static void exibirTodos() {
        if (estoque.isEmpty()) {
            System.out.println("Estoque vazio.");
            return;
        }
        for (Map.Entry<String, Integer> item : estoque.entrySet()) {
            System.out.println(item.getKey() + ": " + item.getValue());
        }
    }
}
