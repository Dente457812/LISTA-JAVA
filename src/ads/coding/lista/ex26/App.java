package ads.coding.lista.ex26;

public class App {

	public static void main(String[] args) {

		CaixaRegistradora caixa1 = new CaixaRegistradora();
		CaixaRegistradora caixa2 = new CaixaRegistradora();

		caixa1.setVendas(100);
		caixa1.setVendas(200.30);
		caixa1.setVendas(300);
		System.out.println("caixa1: " + caixa1.fecharCaixa());

		caixa2.setVendas(1800);
		caixa2.setVendas(2000.30);
		caixa2.setVendas(800);
		System.out.println("caixa2 : " + caixa2.fecharCaixa());

	}

}
