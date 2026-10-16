package lista4.ex4;

public class PagamentoBoleto implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.printf("Boleto: boleto de R$ %.2f gerado%n", valor);
    }

    @Override
    public void cancelarPagamento() {
        System.out.println("Boleto: boleto cancelado antes do vencimento");
    }
}
