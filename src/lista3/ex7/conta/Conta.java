package lista3.ex7.conta;

public class Conta {
    private int numero;
    private String nomeTitular;
    protected double saldo; // protected: a ContaEspecial precisa alterar no sacar()

    public Conta(int numero, String nomeTitular, double saldo) {
        this.numero = numero;
        this.nomeTitular = nomeTitular;
        this.saldo = saldo;
    }

    public Conta(int numero, String nomeTitular) {
        this(numero, nomeTitular, 0);
    }

    public void depositar(double valor) {
        this.saldo += valor;
    }

    public boolean sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void imprimirTipoConta() {
        System.out.println("Conta Comum");
    }

    // Sobrecarga: mesmo nome, parâmetros diferentes
    public void imprimirTipoConta(String s) {
        System.out.println("Conta Comum - String recebida: " + s);
    }

    public int getNumero() {
        return numero;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        return "Conta: " + numero;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) {
            return false;
        } else if (o.getClass() != this.getClass()) {
            return false;
        }
        return ((Conta) o).getNumero() == this.getNumero();
    }

    @Override
    public int hashCode() {
        return numero;
    }
}
