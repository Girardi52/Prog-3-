package lista6.ex4;

import java.util.ArrayList;
import java.util.Scanner;

// Exercício 4: catálogo de livros com menu
public class CatalogoLivros {
    static ArrayList<String> livros = new ArrayList<>();
    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        String opcao;
        do {
            System.out.println("\n1-Adicionar 2-Listar 3-Pesquisar 4-Remover 0-Sair");
            System.out.print("Opção: ");
            opcao = teclado.nextLine().trim();
            switch (opcao) {
                case "1":
                    adicionar();
                    break;
                case "2":
                    listar();
                    break;
                case "3":
                    pesquisar();
                    break;
                case "4":
                    remover();
                    break;
                case "0":
                    System.out.println("Encerrando.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (!opcao.equals("0"));
    }

    static void adicionar() {
        System.out.print("Título: ");
        String titulo = teclado.nextLine().trim();
        livros.add(titulo);
        System.out.println("Livro adicionado: " + titulo);
    }

    static void listar() {
        if (livros.isEmpty()) {
            System.out.println("Catálogo vazio.");
            return;
        }
        for (int i = 0; i < livros.size(); i++) {
            System.out.println(i + " - " + livros.get(i));
        }
        System.out.println("Total de livros: " + livros.size());
    }

    static void pesquisar() {
        System.out.print("Título procurado: ");
        String titulo = teclado.nextLine().trim();
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).equalsIgnoreCase(titulo)) {
                System.out.println("Livro encontrado no índice " + i);
                return;
            }
        }
        System.out.println("Livro não encontrado.");
    }

    static void remover() {
        System.out.print("Índice para remover: ");
        try {
            int indice = Integer.parseInt(teclado.nextLine().trim());
            if (indice >= 0 && indice < livros.size()) {
                System.out.println("Livro removido: " + livros.remove(indice));
            } else {
                System.out.println("Índice inválido.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Digite um número inteiro.");
        }
    }
}
