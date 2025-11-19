package ads.coding.lista.ex07;

public class App {

	public static void main(String[] args) {

		TermometroAmbiente termometro = new TermometroAmbiente();

		System.out.println(termometro.getTemperatura());

		termometro.setTemperatura(18);

		System.out.println(termometro.getTemperatura());
	}

}
