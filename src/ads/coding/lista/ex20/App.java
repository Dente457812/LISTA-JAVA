package ads.coding.lista.ex20;

public class App {

	public static void main(String[] args) {

		Liquidificador liq = new Liquidificador();

		liq.ligar();
		liq.setVelocidade(10);
		System.out.println(liq.getEstado());

		liq.desligar();

		System.out.println(liq.getEstado());

	}

}
