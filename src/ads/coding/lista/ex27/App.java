package ads.coding.lista.ex27;

public class App {

	public static void main(String[] args) {

		Termostato termo1 = new Termostato(26);
		Termostato termo2 = new Termostato(11);

		System.out.println("Termostato1 ");

		termo1.setTemperatura(30);
		termo1.setTemperatura(24);

		System.out.println("Termostato2 ");
		termo2.setTemperatura(5);
		termo2.setTemperatura(40);

	}

}
