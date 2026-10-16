package lista4.ex7;

import lista4.ex7.atletas.Atleta;
import lista4.ex7.atletas.CorredorProfissional;
import lista4.ex7.atletas.NadadorProfissional;
import lista4.ex7.atletas.Triatleta;
import lista4.ex7.enums.NivelAtleta;
import lista4.ex7.interfaces.Ciclista;
import lista4.ex7.interfaces.Corredor;
import lista4.ex7.interfaces.Nadador;

// Exercício 7: plataforma esportiva, organizada em pacotes
public class Principal {
    public static void main(String[] args) {
        Triatleta marina = new Triatleta("Marina", 28, NivelAtleta.PROFISSIONAL);
        CorredorProfissional joao = new CorredorProfissional("João", 24, NivelAtleta.AMADOR);
        NadadorProfissional lia = new NadadorProfissional("Lia", 19, NivelAtleta.NOVATO);
        Triatleta paulo = new Triatleta("Paulo", 31, NivelAtleta.AMADOR);

        // Referências da classe abstrata
        Atleta[] atletas = { marina, joao, lia, paulo };
        for (Atleta a : atletas) {
            a.exibirInformacoes();
        }

        // Referências das interfaces: o mesmo objeto (marina) aparece nas três
        System.out.println("\nExecutando as modalidades:");
        Corredor[] corredores = { joao, marina };
        for (Corredor c : corredores) {
            c.correr();
        }
        Nadador[] nadadores = { lia, marina };
        for (Nadador n : nadadores) {
            n.nadar();
        }
        Ciclista ciclista = marina;
        ciclista.pedalar();

        System.out.println("\nTestando as validações:");
        testarCadastro("", 20);
        testarCadastro("Carlos", -5);
    }

    static void testarCadastro(String nome, int idade) {
        try {
            new CorredorProfissional(nome, idade, NivelAtleta.NOVATO);
            System.out.println("Atleta cadastrado");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
