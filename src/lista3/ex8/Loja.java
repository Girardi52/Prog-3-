package lista3.ex8;

// Exercício 8: código de barras, equals() e busca no vetor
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

    public static void main(String[] args) {
        Produto[] produtos = {
            new Livro("001", "Dom Casmurro", 39.90, "Machado de Assis"),
            new Livro("002", "Vidas Secas", 45.00, "Graciliano Ramos"),
            new CD("003", "Acabou Chorare", 29.90, 10),
            new DVD("004", "Cidade de Deus", 24.90, 130),
            new DVD("005", "Central do Brasil", 19.90, 113)
        };
        for (Produto p : produtos) {
            System.out.println(p);
        }

        // Mesmos dados do CD: um com o mesmo código e outro com código diferente
        Produto mesmoCodigo = new CD("003", "Acabou Chorare", 29.90, 10);
        Produto outroCodigo = new CD("999", "Acabou Chorare", 29.90, 10);

        System.out.print("Busca com o mesmo código: ");
        buscar(mesmoCodigo, produtos);
        System.out.print("Busca com código diferente: ");
        buscar(outroCodigo, produtos);
    }
}
