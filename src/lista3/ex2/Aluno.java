package lista3.ex2;

// Exercício 2: herança e uso do super()
public class Aluno extends Pessoa {
    String matricula;

    public Aluno(String nome, int idade, String matricula) {
        super(nome, idade); // chama o construtor de Pessoa
        this.matricula = matricula;
    }

    void exibir() {
        System.out.println("Nome: " + nome + " | Idade: " + idade + " | Matrícula: " + matricula);
    }

    public static void main(String[] args) {
        Aluno aluno = new Aluno("Ana", 20, "2026001");
        aluno.exibir();
    }
}
