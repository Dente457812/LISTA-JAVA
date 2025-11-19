package ads.coding.lista.ex14;

public class App {

	public static void main(String[] args) {

		BateriaDeCelular bateria = new BateriaDeCelular();
		bateria.consumir(30);
		System.out.println("Nivel da bateria :  " + bateria.getNivel() + "%");

		bateria.consumir(80);
		System.out.println("Nivel da bateria :  " + bateria.getNivel() + "%");

		bateria.carregar(75);
		System.out.println("Nivel da bateria :  " + bateria.getNivel() + "%");

		bateria.carregar(43);
		System.out.println("Nivel da bateria :  " + bateria.getNivel() + "%");

	}

}
