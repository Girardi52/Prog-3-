package lista7.ex3;

import java.io.File;
import java.util.Scanner;

// Exercício 3: informações de um arquivo ou diretório com a classe File
public class AnaliseCaminho {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Caminho: ");
        File recurso = new File(teclado.nextLine().trim());

        if (!recurso.exists()) {
            System.out.println("O caminho não existe.");
        } else {
            System.out.println("Caminho absoluto: " + recurso.getAbsolutePath());
            if (recurso.isFile()) {
                System.out.println("É um arquivo.");
                System.out.println("Tamanho: " + recurso.length() + " bytes");
            } else if (recurso.isDirectory()) {
                System.out.println("É um diretório.");
                File[] itens = recurso.listFiles(); // null se não houver permissão
                if (itens == null) {
                    System.out.println("Não foi possível listar o conteúdo.");
                } else {
                    for (File item : itens) {
                        String tipo = item.isDirectory() ? "[DIR] " : "[ARQ] ";
                        System.out.println(tipo + item.getName());
                    }
                }
            }
        }
        teclado.close();
    }
}
