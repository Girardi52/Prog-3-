package lista1.ex2;

// Exercício 2: verificar se 3 variáveis booleanas são verdadeiras ou falsas
public class VerdadeiroOuFalso {
    public static void main(String[] args) {
        boolean estaChovendo = true;
        boolean temAula = false;
        boolean maiorDeIdade = 20 >= 18; // o resultado da comparação é um boolean

        verificar("estaChovendo", estaChovendo);
        verificar("temAula", temAula);
        verificar("maiorDeIdade", maiorDeIdade);
    }

    static void verificar(String nome, boolean valor) {
        if (valor) {
            System.out.println(nome + " é verdadeira");
        } else {
            System.out.println(nome + " é falsa");
        }
    }
}
