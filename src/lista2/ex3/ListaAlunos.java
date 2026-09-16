package lista2.ex3;

import java.util.ArrayList;
import java.util.Iterator;

// Exercício 3: ArrayList de alunos percorrido com Iterator
public class ListaAlunos {
    public static void main(String[] args) {
        ArrayList<String> alunos = new ArrayList<>();
        alunos.add("Ana");
        alunos.add("Bruno");
        alunos.add("Carla");
        alunos.add("Diego");
        alunos.add("Elisa");

        System.out.println("Lista de alunos:");
        imprimir(alunos);

        // Remover pelo Iterator evita erro por alterar a lista durante o percurso
        Iterator<String> it = alunos.iterator();
        while (it.hasNext()) {
            if (it.next().equals("Carla")) {
                it.remove();
            }
        }

        System.out.println("Lista após remover Carla:");
        imprimir(alunos);
    }

    static void imprimir(ArrayList<String> alunos) {
        Iterator<String> it = alunos.iterator();
        while (it.hasNext()) {
            System.out.println("- " + it.next());
        }
    }
}
