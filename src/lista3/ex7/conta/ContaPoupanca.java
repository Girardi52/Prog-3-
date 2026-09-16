package lista3.ex7.conta;

public class ContaPoupanca extends Conta {
    public ContaPoupanca(int numero, String nomeTitular) {
        super(numero, nomeTitular);
    }

    // percentual em decimal, como no slide: 0.05 = 5%
    public void reajustar(double percentual) {
        double reajuste = this.getSaldo() * percentual;
        this.depositar(reajuste);
    }

    @Override
    public void imprimirTipoConta() {
        System.out.println("Conta Poupança");
    }
}
