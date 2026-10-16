package lista4.ex5;

public class Pedido {
    private int numero;
    private double valor;
    private StatusPedido status;

    public Pedido(int numero, double valor) {
        this.numero = numero;
        this.valor = valor;
        this.status = StatusPedido.AGUARDANDO_PAGAMENTO; // status inicial
    }

    public void alterarStatus(StatusPedido novoStatus) {
        this.status = novoStatus;
    }

    public void exibirMensagem() {
        System.out.printf("Pedido %d (R$ %.2f): ", numero, valor);
        switch (status) {
            case AGUARDANDO_PAGAMENTO:
                System.out.println("aguardando o pagamento.");
                break;
            case PAGO:
                System.out.println("pagamento confirmado, separando os produtos.");
                break;
            case ENVIADO:
                System.out.println("a caminho do endereço de entrega.");
                break;
            case ENTREGUE:
                System.out.println("entregue. Obrigado pela compra!");
                break;
            case CANCELADO:
                System.out.println("cancelado.");
                break;
        }
    }
}
