package lista3.ex9;

public class Livro extends Produto {
    private String autor;

    public Livro(String codigoBarras, String nome, double preco, String autor) {
        super(codigoBarras, nome, preco);
        this.autor = autor;
    }

    @Override
    public String toString() {
        return super.toString() + " | Autor: " + autor;
    }
}
