package lista4.ex4;

public class PagamentoPix implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.printf("Pix: transferência de R$ %.2f enviada na hora%n", valor);
    }

    @Override
    public void cancelarPagamento() {
        System.out.println("Pix: devolução solicitada");
    }
}
