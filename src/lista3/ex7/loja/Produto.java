package lista3.ex7.loja;

public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public String toString() {
        return String.format("Nome: %s | Preço: R$ %.2f", nome, preco);
    }
}
