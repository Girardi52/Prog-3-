package lista4.ex5;

// Exercício 5: enum com switch
public class Principal {
    public static void main(String[] args) {
        Pedido p1 = new Pedido(1, 59.90);
        Pedido p2 = new Pedido(2, 120.00);
        Pedido p3 = new Pedido(3, 89.50);
        Pedido p4 = new Pedido(4, 15.00);

        p2.alterarStatus(StatusPedido.PAGO);
        p3.alterarStatus(StatusPedido.ENVIADO);
        p4.alterarStatus(StatusPedido.CANCELADO);

        p1.exibirMensagem();
        p2.exibirMensagem();
        p3.exibirMensagem();
        p4.exibirMensagem();

        p3.alterarStatus(StatusPedido.ENTREGUE);
        p3.exibirMensagem();
    }
}
