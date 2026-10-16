package lista4.ex3;

// Exercício 3: uma classe implementando três interfaces
public class Principal {
    public static void main(String[] args) {
        Triatleta[] triatletas = { new Triatleta("Marina"), new Triatleta("Paulo") };
        for (Triatleta t : triatletas) {
            t.mostrarModalidades();
            t.nadar();
            t.pedalar();
            t.correr();
        }
    }
}
