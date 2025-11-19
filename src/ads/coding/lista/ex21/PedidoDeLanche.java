package ads.coding.lista.ex21;

public class PedidoDeLanche {
	private boolean bebida;
	private String tamanho;
	private double preco = 30.0;

	public PedidoDeLanche(String tam, boolean escolhaBebida) {
		tamanho = tam;
		bebida = escolhaBebida;
	}

	public double getTotalPedido() {

		switch (tamanho) {
		case "pequeno":
			preco = preco * 1;
			break;
		case "medio":
			preco = preco * 1.5;
			break;
		case "grande":
			preco = preco * 2;
			break;
		default:

			preco = 0;

		}
		return preco;
	}

	public String getDescricao() {
		return "tamanho : " + tamanho + " com adicional? " + (bebida ? "sim " : "nao");
	}
}
