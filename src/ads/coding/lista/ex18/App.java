package ads.coding.lista.ex18;

public class App {

	public static void main(String[] args) {
		AlarmeResidencial alarme = new AlarmeResidencial();

		alarme.detectarEvento();
		alarme.armar();
		alarme.detectarEvento();
		alarme.desarmar();
		alarme.detectarEvento();
	}

}
