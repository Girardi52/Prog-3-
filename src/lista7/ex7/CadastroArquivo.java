package lista7.ex7;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Scanner;

// Exercício 7: cadastro de alunos gravado em alunos.txt (formato nome;curso;nota)
public class CadastroArquivo {
    static final String ARQUIVO = "alunos.txt";
    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        String opcao;
        do {
            System.out.println("\n1-Cadastrar 2-Listar 3-Média das notas 0-Sair");
            System.out.print("Opção: ");
            opcao = teclado.nextLine().trim();
            try {
                switch (opcao) {
                    case "1":
                        cadastrar();
                        break;
                    case "2":
                        listar();
                        break;
                    case "3":
                        exibirMedia();
                        break;
                    case "0":
                        System.out.println("Encerrando.");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (IOException e) {
                System.out.println("Erro no arquivo: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Nota inválida.");
            }
        } while (!opcao.equals("0"));
    }

    static void cadastrar() throws IOException {
        System.out.print("Nome: ");
        String nome = teclado.nextLine().trim().replace(";", ","); // ; é o separador
        System.out.print("Curso: ");
        String curso = teclado.nextLine().trim().replace(";", ",");
        System.out.print("Nota: ");
        double nota = Double.parseDouble(teclado.nextLine().trim().replace(",", "."));

        // true: acrescenta no final em vez de apagar o arquivo
        try (PrintStream saida = new PrintStream(new FileOutputStream(ARQUIVO, true))) {
            saida.println(nome + ";" + curso + ";" + nota);
            if (saida.checkError()) {
                throw new IOException("falha ao gravar");
            }
        }
        System.out.println("Aluno gravado.");
    }

    // Lê todos os registros; a lista volta vazia se não houver dados
    static ArrayList<String> lerRegistros() throws IOException {
        ArrayList<String> registros = new ArrayList<>();
        if (!new File(ARQUIVO).exists()) {
            System.out.println("O arquivo " + ARQUIVO + " ainda não existe.");
            return registros;
        }
        try (BufferedReader buffer = new BufferedReader(
                new InputStreamReader(new FileInputStream(ARQUIVO)))) {
            String linha;
            while ((linha = buffer.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    registros.add(linha);
                }
            }
        }
        if (registros.isEmpty()) {
            System.out.println("O arquivo está vazio.");
        }
        return registros;
    }

    static void listar() throws IOException {
        for (String registro : lerRegistros()) {
            String[] dados = registro.split(";");
            System.out.println("Nome: " + dados[0] + " | Curso: " + dados[1] + " | Nota: " + dados[2]);
        }
    }

    static void exibirMedia() throws IOException {
        ArrayList<String> registros = lerRegistros();
        if (!registros.isEmpty()) {
            System.out.printf("Média das notas: %.2f%n", calcularMedia(registros));
        }
    }

    static double calcularMedia(ArrayList<String> registros) {
        double soma = 0;
        for (String registro : registros) {
            soma += Double.parseDouble(registro.split(";")[2]);
        }
        return soma / registros.size();
    }
}
