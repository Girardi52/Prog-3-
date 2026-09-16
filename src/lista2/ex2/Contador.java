package lista2.ex2;

// Exercício 2: contar as instâncias com um atributo estático
public class Contador {
    // static: pertence à classe, então é compartilhado por todos os objetos
    static int totalObjetos = 0;

    public Contador() {
        totalObjetos++;
    }

    static void mostrarTotal() {
        System.out.println("Total de objetos criados: " + totalObjetos);
    }

    public static void main(String[] args) {
        Contador.mostrarTotal();
        new Contador();
        new Contador();
        new Contador();
        Contador.mostrarTotal();
    }
}
