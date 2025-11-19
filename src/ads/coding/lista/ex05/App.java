package ads.coding.lista.ex05;

public class App {

	public static void main(String[] args) {
		TelevisaoSimples tv1 = new TelevisaoSimples();
		TelevisaoSimples tv2 = new TelevisaoSimples();
		System.out.println("tv1");
		tv1.ligar();
		tv1.setCanal(2.1);
		tv1.setVolume(-4);
		tv1.desligar();

		System.out.println("tv2");
		tv2.ligar();
		tv2.setCanal(-11.2);
		tv2.setVolume(20);
		tv2.desligar();

	}

}
