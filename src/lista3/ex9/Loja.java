package lista3.ex9;

import java.util.Arrays;

// Exercício 9: ordenação com Comparable e Arrays.sort()
public class Loja {
    static void buscar(Produto procurado, Produto[] produtos) {
        for (int i = 0; i < produtos.length; i++) {
            if (produtos[i].equals(procurado)) {
                System.out.println("Produto encontrado na posição " + i);
                return;
            }
        }
        System.out.println("Produto não encontrado");
    }

    static void imprimir(Produto[] produtos) {
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        Produto[] produtos = {
            new Livro("001", "Dom Casmurro", 39.90, "Machado de Assis"),
            new Livro("002", "Vidas Secas", 45.00, "Graciliano Ramos"),
            new CD("003", "Acabou Chorare", 29.90, 10),
            new DVD("004", "Cidade de Deus", 24.90, 130),
            new DVD("005", "Central do Brasil", 19.90, 113)
        };
        System.out.println("Ordem original:");
        imprimir(produtos);

        System.out.print("Busca com o mesmo código: ");
        buscar(new CD("003", "Acabou Chorare", 29.90, 10), produtos);
        System.out.print("Busca com código diferente: ");
        buscar(new CD("999", "Acabou Chorare", 29.90, 10), produtos);

        Arrays.sort(produtos); // usa o compareTo() de Produto
        System.out.println("\nOrdenado por nome:");
        imprimir(produtos);

        Produto.ordenarPorPreco = true;
        Arrays.sort(produtos);
        System.out.println("\nOrdenado por preço:");
        imprimir(produtos);
    }
}
