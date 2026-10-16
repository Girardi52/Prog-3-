package lista4.ex7.atletas;

import lista4.ex7.enums.NivelAtleta;
import lista4.ex7.interfaces.Ciclista;
import lista4.ex7.interfaces.Corredor;
import lista4.ex7.interfaces.Nadador;

public class Triatleta extends Atleta implements Corredor, Nadador, Ciclista {
    public Triatleta(String nome, int idade, NivelAtleta nivel) {
        super(nome, idade, nivel);
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando");
    }

    @Override
    public void pedalar() {
        System.out.println(getNome() + " está pedalando");
    }

    @Override
    public void exibirModalidades() {
        System.out.println("Modalidades: corrida, natação e ciclismo");
    }
}
