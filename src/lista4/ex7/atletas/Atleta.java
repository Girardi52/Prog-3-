package lista4.ex7.atletas;

import lista4.ex7.enums.NivelAtleta;

public abstract class Atleta {
    private String nome;
    private int idade;
    private NivelAtleta nivel;

    public Atleta(String nome, int idade, NivelAtleta nivel) {
        // Validações do desafio adicional
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio");
        }
        if (idade < 0) {
            throw new IllegalArgumentException("A idade não pode ser negativa");
        }
        this.nome = nome;
        this.idade = idade;
        this.nivel = nivel;
    }

    public abstract void exibirModalidades();

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome + " | Idade: " + idade + " | Nível: " + nivel);
        exibirModalidades();
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public NivelAtleta getNivel() {
        return nivel;
    }
}
