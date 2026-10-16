package lista4.ex6;

public class Usuario {
    private String nome;
    private NivelAcesso nivel;

    public Usuario(String nome, NivelAcesso nivel) {
        this.nome = nome;
        this.nivel = nivel;
    }

    public boolean verificarPermissao(String recurso) {
        switch (recurso) {
            case "CONSULTAR":
                return true; // todos os níveis podem consultar
            case "EDITAR":
                return nivel == NivelAcesso.INTERMEDIARIO || nivel == NivelAcesso.ADMIN;
            case "GERENCIAR_USUARIOS":
                return nivel == NivelAcesso.ADMIN;
            default:
                return false; // recurso desconhecido
        }
    }

    public String getNome() {
        return nome;
    }

    public NivelAcesso getNivel() {
        return nivel;
    }
}
