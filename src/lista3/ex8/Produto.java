package lista3.ex8;

public class Produto {
    private String codigoBarras;
    private String nome;
    private double preco;

    public Produto(String codigoBarras, String nome, double preco) {
        this.codigoBarras = codigoBarras;
        this.nome = nome;
        this.preco = preco;
    }

    // Dois produtos são iguais se tiverem o mesmo código de barras
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Produto)) {
            return false;
        }
        return ((Produto) o).codigoBarras.equals(this.codigoBarras);
    }

    @Override
    public int hashCode() {
        return codigoBarras.hashCode();
    }

    @Override
    public String toString() {
        return String.format("[%s] Nome: %s | Preço: R$ %.2f", codigoBarras, nome, preco);
    }
}
