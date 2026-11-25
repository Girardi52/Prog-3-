package lista6.ex5;

import java.util.HashSet;
import java.util.Scanner;

// Exercício 5: participantes sem duplicatas
public class ParticipantesEvento {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        HashSet<String> participantes = new HashSet<>();

        while (true) {
            System.out.print("Participante (ou 'fim'): ");
            String nome = teclado.nextLine().trim();
            if (nome.equalsIgnoreCase("fim")) {
                break;
            }
            // add() devolve false quando o nome já está no conjunto
            if (!participantes.add(nome)) {
                System.out.println(nome + " já estava registrado, não foi duplicado.");
            }
        }

        System.out.println("Participantes:");
        for (String p : participantes) {
            System.out.println("- " + p);
        }
        System.out.println("Total de participantes: " + participantes.size());

        System.out.print("Verificar inscrição de: ");
        String busca = teclado.nextLine().trim();
        if (participantes.contains(busca)) {
            System.out.println(busca + " está inscrito(a).");
        } else {
            System.out.println(busca + " não está inscrito(a).");
        }
        teclado.close();
    }
}
