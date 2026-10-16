package lista4.ex6;

// Exercício 6: permissões de acesso com enum
public class Principal {
    public static void main(String[] args) {
        Usuario[] usuarios = {
            new Usuario("Ana", NivelAcesso.BASICO),
            new Usuario("Bruno", NivelAcesso.INTERMEDIARIO),
            new Usuario("Carla", NivelAcesso.ADMIN)
        };
        String[] recursos = { "CONSULTAR", "EDITAR", "GERENCIAR_USUARIOS" };

        for (Usuario u : usuarios) {
            System.out.println(u.getNome() + " (" + u.getNivel() + "):");
            for (String recurso : recursos) {
                String resultado = u.verificarPermissao(recurso) ? "permitido" : "negado";
                System.out.println("  " + recurso + ": " + resultado);
            }
        }
    }
}
