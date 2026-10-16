package lista4.ex4;

// Exercício 4: formas de pagamento com interface
public class Principal {
    public static void main(String[] args) {
        Pagamento[] pagamentos = { new PagamentoCartao(), new PagamentoPix(), new PagamentoBoleto() };
        double valor = 100;
        for (Pagamento p : pagamentos) {
            p.processarPagamento(valor);
            p.cancelarPagamento();
            valor += 50;
        }
    }
}
