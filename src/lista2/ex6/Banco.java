package lista2.ex6;

import java.util.ArrayList;
import java.util.Iterator;

// Exercício 6: ArrayList de contas e soma dos saldos
public class Banco {
    public static void main(String[] args) {
        ArrayList<ContaBancaria> contas = new ArrayList<>();
        contas.add(new ContaBancaria(101, "Ana", 1500.00));
        contas.add(new ContaBancaria(102, "Bruno", 320.50));
        contas.add(new ContaBancaria(103, "Carla", 2780.25));

        double total = 0;
        Iterator<ContaBancaria> it = contas.iterator();
        while (it.hasNext()) {
            ContaBancaria conta = it.next();
            System.out.println("Conta " + conta.numero + " - Titular: " + conta.titular);
            total += conta.saldo;
        }
        System.out.printf("Saldo total no banco: R$ %.2f%n", total);
    }
}
