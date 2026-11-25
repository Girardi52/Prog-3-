package lista7.ex1;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

// Exercício 1: ler um arquivo de texto linha por linha
public class LeituraArquivo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Caminho do arquivo: ");
        String caminho = teclado.nextLine().trim();

        // O try com parênteses fecha os fluxos sozinho no final, mesmo com erro
        try (FileInputStream arquivo = new FileInputStream(caminho);
                InputStreamReader leitor = new InputStreamReader(arquivo);
                BufferedReader buffer = new BufferedReader(leitor)) {
            String linha = buffer.readLine();
            while (linha != null) {
                System.out.println(linha);
                linha = buffer.readLine();
            }
        } catch (IOException e) {
            System.out.println("Não foi possível abrir ou ler o arquivo: " + e.getMessage());
        }
        teclado.close();
    }
}
