package lista2.ex7;

import java.util.ArrayList;
import java.util.Iterator;

// Exercício 7: validação de nomes e busca em lista
public class CadastroPessoa {
    static boolean validarNome(String nome) {
        // O teste de null vem primeiro para não chamar trim() em algo nulo
        return nome != null && !nome.trim().isEmpty() && nome.trim().length() >= 3;
    }

    static boolean buscar(ArrayList<String> lista, String busca) {
        Iterator<String> it = lista.iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(busca)) {
                return true;
            }
        }
        return false;
    }

    static void cadastrar(ArrayList<String> lista, String nome) {
        if (validarNome(nome)) {
            lista.add(nome.trim());
            System.out.println("Cadastrado: " + nome.trim());
        } else {
            System.out.println("Nome inválido: " + nome);
        }
    }

    public static void main(String[] args) {
        ArrayList<String> usuarios = new ArrayList<>();
        cadastrar(usuarios, "Mariana");
        cadastrar(usuarios, "Pedro");
        cadastrar(usuarios, "  Lucas ");
        cadastrar(usuarios, "Rafaela");

        // Casos inválidos
        cadastrar(usuarios, "Jo");
        cadastrar(usuarios, "   ");
        cadastrar(usuarios, null);

        System.out.println("Busca por PEDRO: " + buscar(usuarios, "PEDRO"));
        System.out.println("Busca por Carlos: " + buscar(usuarios, "Carlos"));
    }
}
