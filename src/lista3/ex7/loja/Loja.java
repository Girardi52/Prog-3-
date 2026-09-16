package lista3.ex7.loja;

// Exercício 7 (a-d): hierarquia de produtos de uma loja
public class Loja {
    public static void main(String[] args) {
        Produto[] produtos = {
            new Livro("Dom Casmurro", 39.90, "Machado de Assis"),
            new Livro("Vidas Secas", 45.00, "Graciliano Ramos"),
            new CD("Acabou Chorare", 29.90, 10),
            new DVD("Cidade de Deus", 24.90, 130),
            new DVD("Central do Brasil", 19.90, 113)
        };
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }
}
