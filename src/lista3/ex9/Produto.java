package lista3.ex9;

public class Produto implements Comparable<Produto> {
    // Define o critério usado no compareTo(): nome (padrão) ou preço
    static boolean ordenarPorPreco = false;

    private String codigoBarras;
    private String nome;
    private double preco;

    public Produto(String codigoBarras, String nome, double preco) {
        this.codigoBarras = codigoBarras;
        this.nome = nome;
        this.preco = preco;
    }

    // Negativo: this vem antes | zero: empate | positivo: this vem depois
    @Override
    public int compareTo(Produto outro) {
        if (ordenarPorPreco) {
            return Double.compare(this.preco, outro.preco);
        }
        return this.nome.compareToIgnoreCase(outro.nome);
    }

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
