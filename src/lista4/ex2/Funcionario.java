package lista4.ex2;

public abstract class Funcionario {
    protected String nome;
    protected String matricula;
    protected double salarioBase;

    public Funcionario(String nome, String matricula, double salarioBase) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();

    public void exibir() {
        System.out.printf("%s (matrícula %s) - Salário: R$ %.2f%n", nome, matricula, calcularSalario());
    }
}
