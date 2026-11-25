package lista7.ex5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

// Exercício 5: contar linhas, palavras e caracteres
public class ContagemTexto {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Caminho do arquivo: ");
        String caminho = teclado.nextLine().trim();

        int linhas = 0;
        int palavras = 0;
        int caracteres = 0; // sem contar as quebras de linha
        String maiorLinha = "";

        try (BufferedReader buffer = new BufferedReader(new FileReader(caminho))) {
            String linha;
            while ((linha = buffer.readLine()) != null) {
                linhas++;
                caracteres += linha.length();
                if (!linha.trim().isEmpty()) {
                    palavras += linha.trim().split("\\s+").length; // separa por espaços
                }
                if (linha.length() > maiorLinha.length()) {
                    maiorLinha = linha;
                }
            }
            System.out.println("Linhas: " + linhas);
            System.out.println("Palavras: " + palavras);
            System.out.println("Caracteres: " + caracteres);
            System.out.println("Maior linha (" + maiorLinha.length() + " caracteres): " + maiorLinha);
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
        teclado.close();
    }
}
