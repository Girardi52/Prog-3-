package lista3.ex1;

// Exercício 1: dois construtores (sobrecarga de construtor)
public class Livro {
    String titulo;
    String autor;

    public Livro() {
        this.titulo = "Sem título";
        this.autor = "Autor desconhecido";
    }

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    void exibir() {
        System.out.println("Título: " + titulo + " | Autor: " + autor);
    }

    public static void main(String[] args) {
        Livro padrao = new Livro();
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis");
        padrao.exibir();
        livro.exibir();
    }
}
