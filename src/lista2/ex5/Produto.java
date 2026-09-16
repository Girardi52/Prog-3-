package lista2.ex5;

public class Produto {
    int id;
    String nome;
    double preco;

    public Produto(int id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    void aplicarDesconto(double porcentagem) {
        preco = preco - preco * porcentagem / 100;
    }

    void exibirDetalhes() {
        System.out.printf("ID: %d | Nome: %s | Preço: R$ %.2f%n", id, nome, preco);
    }
}
