package lista6.ex7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

// Exercício 7: notas de alunos com Map<String, List<Double>>
public class RegistroNotas {
    static Map<String, List<Double>> notas = new HashMap<>();
    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        String opcao;
        do {
            System.out.println("\n1-Adicionar nota 2-Listar 3-Consultar 4-Remover 0-Sair");
            System.out.print("Opção: ");
            opcao = teclado.nextLine().trim();
            switch (opcao) {
                case "1":
                    adicionarNota();
                    break;
                case "2":
                    listar();
                    break;
                case "3":
                    consultar();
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

    static void adicionarNota() {
        System.out.print("Aluno: ");
        String aluno = teclado.nextLine().trim();
        System.out.print("Nota: ");
        try {
            double nota = Double.parseDouble(teclado.nextLine().trim().replace(",", "."));
            // Na primeira nota do aluno, cria a lista dele
            if (!notas.containsKey(aluno)) {
                notas.put(aluno, new ArrayList<>());
            }
            notas.get(aluno).add(nota);
            System.out.println("Nota registrada.");
        } catch (NumberFormatException e) {
            System.out.println("Nota inválida.");
        }
    }

    static double calcularMedia(List<Double> lista) {
        double soma = 0;
        for (double nota : lista) {
            soma += nota;
        }
        return soma / lista.size();
    }

    static void exibirAluno(String aluno) {
        List<Double> lista = notas.get(aluno);
        System.out.printf("%s - Notas: %s - Média: %.2f%n", aluno, lista, calcularMedia(lista));
    }

    static void listar() {
        if (notas.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        for (String aluno : notas.keySet()) {
            exibirAluno(aluno);
        }
    }

    static void consultar() {
        System.out.print("Aluno: ");
        String aluno = teclado.nextLine().trim();
        if (notas.containsKey(aluno)) {
            exibirAluno(aluno);
        } else {
            System.out.println("Aluno não encontrado.");
        }
    }

    static void remover() {
        System.out.print("Aluno: ");
        String aluno = teclado.nextLine().trim();
        if (notas.remove(aluno) == null) {
            System.out.println("Aluno não encontrado.");
        } else {
            System.out.println("Aluno removido. Dados atualizados:");
            listar();
        }
    }
}
