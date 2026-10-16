package lista4.ex1;

// Exercício 1: classe abstrata ContaBancaria
public class Principal {
    static void testarSaque(ContaBancaria conta, double valor) {
        if (conta.sacar(valor)) {
            System.out.printf("Saque de R$ %.2f realizado%n", valor);
        } else {
            System.out.printf("Saque de R$ %.2f negado%n", valor);
        }
    }

    public static void main(String[] args) {
        ContaBancaria corrente = new ContaCorrente("Ana", 100);
        ContaBancaria poupanca = new ContaPoupanca("Bruno", 100);

        System.out.println("Conta corrente:");
        corrente.depositar(50);
        testarSaque(corrente, 100);  // sai 101 por causa da taxa
        testarSaque(corrente, 49);   // negado: precisaria de 50 e só tem 49
        testarSaque(corrente, -10);  // valor inválido

        System.out.println("Conta poupança:");
        poupanca.depositar(50);
        testarSaque(poupanca, 150);  // sem taxa, pode sacar tudo
        testarSaque(poupanca, 1);    // negado: saldo zerado

        System.out.println("Saldos finais:");
        corrente.exibirSaldo();
        poupanca.exibirSaldo();
    }
}
