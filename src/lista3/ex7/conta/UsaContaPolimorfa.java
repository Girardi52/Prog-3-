package lista3.ex7.conta;

import java.util.Scanner;

// Exercício 7 (exemplos da aula): o tipo real da conta é escolhido em tempo de execução
public class UsaContaPolimorfa {
    public static void main(String[] args) {
        testarMetodos();

        Conta c = null;
        Scanner scan = new Scanner(System.in);
        System.out.println("Qual tipo de conta deseja criar para José?");
        System.out.println("1 - Conta comum");
        System.out.println("2 - Conta especial");
        System.out.println("3 - Conta poupança");
        int opcao = scan.nextInt();
        switch (opcao) {
            case 1:
                c = new Conta(1, "José");
                break;
            case 2:
                c = new ContaEspecial(1, "José", 100.00);
                break;
            case 3:
                c = new ContaPoupanca(1, "José");
                break;
        }
        if (c == null) {
            System.out.println("Opção inválida.");
        } else {
            c.imprimirTipoConta();
        }
        scan.close();
    }

    static void testarMetodos() {
        ContaEspecial especial = new ContaEspecial(2, "Maria", 200);
        especial.depositar(100);
        System.out.println("Especial, saque de 250 (usa o limite): " + especial.sacar(250));
        System.out.println("Saldo: " + especial.getSaldo());
        System.out.println("Especial, saque de 100 (passa do limite): " + especial.sacar(100));

        ContaPoupanca poupanca = new ContaPoupanca(3, "Carlos");
        poupanca.depositar(1000);
        poupanca.reajustar(0.05);
        System.out.println("Poupança após reajuste de 5%: " + poupanca.getSaldo());
    }
}
