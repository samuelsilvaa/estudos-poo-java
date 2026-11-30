package designpatterns.estruturais.facade;

public class TesteFacade {
    public static void main(String[] args) {

        // 1. criar 3 objetos:
        Estoque estoque = new Estoque();
        Pagamento pagamento = new Pagamento();
        Entrega entrega = new Entrega();

        // 2. cria um pedido passando os 3 objetos:
        PedidoFacade facade = new PedidoFacade(estoque, pagamento, entrega);

        //3. finaliza o pedido:
        facade.finalizarPedido();

    }
}
