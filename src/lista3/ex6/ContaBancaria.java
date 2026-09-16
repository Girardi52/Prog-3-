package lista3.ex6;

// Exercício 6: sobrescrita de toString() e equals()
public class ContaBancaria {
    private int numero;

    public ContaBancaria(int numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Conta: " + numero;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || o.getClass() != this.getClass()) {
            return false;
        }
        return ((ContaBancaria) o).numero == this.numero;
    }

    // Objetos iguais no equals() precisam ter o mesmo hashCode()
    @Override
    public int hashCode() {
        return numero;
    }

    public static void main(String[] args) {
        ContaBancaria c1 = new ContaBancaria(123);
        ContaBancaria c2 = new ContaBancaria(123);
        ContaBancaria c3 = new ContaBancaria(456);

        System.out.println(c1); // chama o toString() automaticamente
        System.out.println("c1 == c2: " + (c1 == c2)); // compara as referências
        System.out.println("c1.equals(c2): " + c1.equals(c2)); // compara os números
        System.out.println("c1.equals(c3): " + c1.equals(c3));
    }
}
