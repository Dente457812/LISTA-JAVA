package ads.coding.lista.ex29;

public class App {

	public static void main(String[] args) {

		TanqueDeAgua tanque = new TanqueDeAgua();

		tanque.encher(450);
		System.out.println("Nivel do tanque: " + tanque.getNivel() + "L");

		tanque.encher(90);
		System.out.println("Nivel do tanque: " + tanque.getNivel() + "L");

		tanque.esvaziar(250);
		System.out.println("Nivel do tanque: " + tanque.getNivel() + "L");

		tanque.esvaziar(420);
		System.out.println("Nivel do tanque: " + tanque.getNivel() + "L");
	}

}
