package lista4.ex7.atletas;

import lista4.ex7.enums.NivelAtleta;
import lista4.ex7.interfaces.Nadador;

public class NadadorProfissional extends Atleta implements Nadador {
    public NadadorProfissional(String nome, int idade, NivelAtleta nivel) {
        super(nome, idade, nivel);
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando");
    }

    @Override
    public void exibirModalidades() {
        System.out.println("Modalidade: natação");
    }
}
