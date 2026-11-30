package designpatterns.estruturais.facade;


public class PedidoFacade {

    Estoque estoque;
    Pagamento pagamento;
    Entrega entrega;

    public PedidoFacade(Estoque estoque, Pagamento pagamento, Entrega entrega){
        this.estoque = estoque;
        this.pagamento = pagamento;
        this.entrega = entrega;
    }


    public void finalizarPedido() {
        estoque.verificarEstoque();
        pagamento.processarPagamento();
        entrega.enviarPedido();
    }

}
