package lista4.ex4;

public class PagamentoCartao implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.printf("Cartão: compra de R$ %.2f aprovada%n", valor);
    }

    @Override
    public void cancelarPagamento() {
        System.out.println("Cartão: compra estornada na fatura");
    }
}
