package ads.coding.lista.ex22;

public class App {

	public static void main(String[] args) {

		FornoEletrico forno1 = new FornoEletrico(false, 0);
		FornoEletrico forno2 = new FornoEletrico(true, 180);

		forno1.ligar();
		forno1.setTemperatura(100);
		System.out.println("forno1 : " + forno1.getEstado());

		System.out.println("forno2 : " + forno2.getEstado());
		forno2.desligar();
		System.out.println("forno2 : " + forno2.getEstado());
	}

}
