package lista3.ex3;

// Exercício 3: atributos privados com get e set
public class TestaAluno {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Bruno", 19, "2026002");
        System.out.println("Antes:");
        exibir(aluno);

        aluno.setNome("Bruno Silva");
        aluno.setIdade(20);
        aluno.setMatricula("2026099");
        System.out.println("Depois:");
        exibir(aluno);
    }

    static void exibir(Aluno a) {
        System.out.println(a.getNome() + " | " + a.getIdade() + " anos | " + a.getMatricula());
    }
}
