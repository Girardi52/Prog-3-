package lista7.ex4;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

// Exercício 4: copiar um arquivo byte a byte (serve para texto e imagem)
public class CopiaArquivo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Arquivo de origem: ");
        File origem = new File(teclado.nextLine().trim());
        System.out.print("Arquivo de destino: ");
        File destino = new File(teclado.nextLine().trim());

        try {
            // Abrir o destino apaga o conteúdo dele, então não pode ser o próprio arquivo
            if (origem.getCanonicalPath().equals(destino.getCanonicalPath())) {
                System.out.println("Origem e destino são o mesmo arquivo.");
            } else {
                copiar(origem, destino);
                System.out.println("Cópia concluída: " + destino.length() + " bytes.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("Origem inexistente ou destino inválido: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Falha na leitura ou escrita: " + e.getMessage());
        }
        teclado.close();
    }

    static void copiar(File origem, File destino) throws IOException {
        try (FileInputStream entrada = new FileInputStream(origem);
                FileOutputStream saida = new FileOutputStream(destino)) {
            byte[] bloco = new byte[1024];
            int lidos = entrada.read(bloco); // quantidade lida, ou -1 no fim
            while (lidos != -1) {
                saida.write(bloco, 0, lidos);
                lidos = entrada.read(bloco);
            }
        }
    }
}
