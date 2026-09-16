package lista2.ex1;

// Exercício 1: duas instâncias da classe Carro
public class TestaCarro {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.marca = "Fiat";
        carro1.modelo = "Uno";
        carro1.ano = 2012;

        Carro carro2 = new Carro();
        carro2.marca = "Volkswagen";
        carro2.modelo = "Gol";
        carro2.ano = 2018;

        carro1.exibirInfo();
        carro2.exibirInfo();
    }
}
