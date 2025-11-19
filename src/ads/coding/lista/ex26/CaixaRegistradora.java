package ads.coding.lista.ex26;

public class CaixaRegistradora {
	private double totalDeVendas;

	public CaixaRegistradora() {
		this.totalDeVendas = 0;

	}

	public void setVendas(double valor) {

		if (valor > 0) {
			totalDeVendas += valor;
		}
	}

	public String fecharCaixa() {
		return "caixa fechado valor R$  " + totalDeVendas;
	}
}
