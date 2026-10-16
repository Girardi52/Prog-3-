package lista4.ex2;

public class FuncionarioCLT extends Funcionario {
    public FuncionarioCLT(String nome, String matricula, double salarioBase) {
        super(nome, matricula, salarioBase);
    }

    @Override
    public double calcularSalario() {
        return salarioBase * 1.10; // adicional fixo de 10%
    }
}
