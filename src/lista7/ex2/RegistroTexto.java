package lista7.ex2;

import java.io.IOException;
import java.io.PrintStream;
import java.util.Scanner;

// Exercício 2: gravar linhas em anotacoes.txt até o usuário digitar FIM
public class RegistroTexto {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        try (PrintStream saida = new PrintStream("anotacoes.txt")) {
            System.out.println("Digite as linhas (FIM para encerrar):");
            String linha = teclado.nextLine();
            while (!linha.equals("FIM")) {
                saida.println(linha);
                linha = teclado.nextLine();
            }
            // O PrintStream não lança exceção ao gravar; checkError() informa se houve problema
            if (saida.checkError()) {
                System.out.println("Ocorreu um problema na gravação.");
            } else {
                System.out.println("Gravação concluída em anotacoes.txt");
            }
        } catch (IOException e) {
            System.out.println("Não foi possível criar o arquivo: " + e.getMessage());
        }
        teclado.close();
    }
}
