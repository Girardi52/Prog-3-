package lista2.ex5;

// Exercício 5: descontos em dois produtos
public class TestaProduto {
    public static void main(String[] args) {
        Produto p1 = new Produto(1, "Teclado", 150.00);
        Produto p2 = new Produto(2, "Monitor", 800.00);

        System.out.println("Antes do desconto:");
        p1.exibirDetalhes();
        p2.exibirDetalhes();

        p1.aplicarDesconto(10);
        p2.aplicarDesconto(15);

        System.out.println("Depois do desconto:");
        p1.exibirDetalhes();
        p2.exibirDetalhes();
    }
}
