package lista7.ex6;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

// Exercício 6: menu de operações em um diretório com a classe File
public class OrganizadorArquivos {
    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Caminho do diretório: ");
        File dir = new File(teclado.nextLine().trim());

        String opcao;
        do {
            System.out.println("\n1-Verificar 2-Criar diretório 3-Listar 4-Caminhos e tamanhos 5-Novo arquivo 0-Sair");
            System.out.print("Opção: ");
            opcao = teclado.nextLine().trim();
            switch (opcao) {
                case "1":
                    System.out.println(dir.isDirectory() ? "O diretório existe." : "O diretório não existe.");
                    break;
                case "2":
                    criarDiretorio(dir);
                    break;
                case "3":
                    listar(dir);
                    break;
                case "4":
                    exibirDetalhes(dir);
                    break;
                case "5":
                    criarArquivo(dir);
                    break;
                case "0":
                    System.out.println("Encerrando.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (!opcao.equals("0"));
    }

    static void criarDiretorio(File dir) {
        if (dir.exists()) {
            System.out.println("Esse caminho já existe.");
        } else if (dir.mkdirs()) {
            System.out.println("Diretório criado.");
        } else {
            System.out.println("Não foi possível criar o diretório.");
        }
    }

    // Devolve o conteúdo, ou null (com mensagem) se o diretório não for válido
    static File[] obterItens(File dir) {
        if (!dir.isDirectory()) {
            System.out.println("O caminho não é um diretório válido.");
            return null;
        }
        File[] itens = dir.listFiles();
        if (itens == null) {
            System.out.println("Não foi possível ler o diretório.");
        } else if (itens.length == 0) {
            System.out.println("Diretório vazio.");
        }
        return itens;
    }

    static void listar(File dir) {
        File[] itens = obterItens(dir);
        if (itens != null) {
            for (File item : itens) {
                System.out.println((item.isDirectory() ? "[DIR] " : "[ARQ] ") + item.getName());
            }
        }
    }

    static void exibirDetalhes(File dir) {
        File[] itens = obterItens(dir);
        if (itens != null) {
            for (File item : itens) {
                if (item.isFile()) {
                    System.out.println(item.getAbsolutePath() + " - " + item.length() + " bytes");
                }
            }
        }
    }

    static void criarArquivo(File dir) {
        if (!dir.isDirectory()) {
            System.out.println("O caminho não é um diretório válido.");
            return;
        }
        System.out.print("Nome do arquivo (ex: notas.txt): ");
        File novo = new File(dir, teclado.nextLine().trim());
        try {
            // createNewFile() devolve false se o arquivo já existir
            if (novo.createNewFile()) {
                System.out.println("Arquivo criado: " + novo.getAbsolutePath());
            } else {
                System.out.println("Já existe um arquivo com esse nome.");
            }
        } catch (IOException e) {
            System.out.println("Não foi possível criar o arquivo: " + e.getMessage());
        }
    }
}
