package lista4.ex1;

public class ContaCorrente extends ContaBancaria {
    private static final double TAXA_SAQUE = 1.00;

    public ContaCorrente(String titular, double saldo) {
        super(titular, saldo);
    }

    @Override
    public boolean sacar(double valor) {
        // O saldo precisa cobrir o saque e também a taxa
        if (valor <= 0 || valor + TAXA_SAQUE > saldo) {
            return false;
        }
        saldo -= valor + TAXA_SAQUE;
        return true;
    }

    @Override
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }
}
