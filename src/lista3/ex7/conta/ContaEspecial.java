package lista3.ex7.conta;

public class ContaEspecial extends Conta {
    private double limite;

    public ContaEspecial(int numero, String nomeTitular, double limite) {
        super(numero, nomeTitular);
        this.limite = limite;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    // Na conta especial o saque pode usar o limite (o saldo fica negativo)
    @Override
    public boolean sacar(double valor) {
        if (valor <= this.limite + this.saldo) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    @Override
    public void imprimirTipoConta() {
        System.out.println("Conta Especial");
    }
}
