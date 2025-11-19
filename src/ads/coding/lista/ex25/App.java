package ads.coding.lista.ex25;

public class App {

	public static void main(String[] args) {
		CaixaDeSom caixa = new CaixaDeSom();

		caixa.ligar();
		caixa.setVolume(98);
		System.out.println(caixa.getEstado());

		caixa.setmodoMudo(true);
		System.out.println(caixa.getEstado());

	}

}
