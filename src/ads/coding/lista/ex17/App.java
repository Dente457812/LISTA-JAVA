package ads.coding.lista.ex17;

public class App {

	public static void main(String[] args) {

		Bicicleta bice = new Bicicleta();

		bice.aumentarMarcha();
		bice.pedalar(1000);
		System.out.println(bice.getEstado());

		bice.diminuirMarcha();
		bice.pedalar(600);
		System.out.println(bice.getEstado());
	}

}
