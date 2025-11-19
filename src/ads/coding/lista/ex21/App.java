package ads.coding.lista.ex21;

public class App {

	public static void main(String[] args) {

		PedidoDeLanche lanche1 = new PedidoDeLanche("medio", true);
		System.out.println("pedido1 " + lanche1.getDescricao() + "  preco R$ " + lanche1.getTotalPedido());

		PedidoDeLanche lanche2 = new PedidoDeLanche("grande", false);
		System.out.println("pedido2 " + lanche2.getDescricao() + "  preco R$ " + lanche2.getTotalPedido());

		PedidoDeLanche lanche3 = new PedidoDeLanche("pequeno", true);
		System.out.println("pedido3 " + lanche3.getDescricao() + "  preco R$ " + lanche3.getTotalPedido());

	}

}
