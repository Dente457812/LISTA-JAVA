package ads.coding.lista.ex12;

public class App {

	public static void main(String[] args) {
		Cronometro cron1 = new Cronometro();
		Cronometro cron2 = new Cronometro();

		System.out.println("Cronometro 1");

		cron1.iniciar();
		cron1.setTempo(10);
		cron1.setTempo(25);
		cron1.getTempoDecorrido();
		cron1.parar();

		System.out.println("Cronometro 2");

		cron2.iniciar();
		cron2.setTempo(10);
		cron2.setTempo(25);
		cron2.zerar();
		cron2.getTempoDecorrido();
		cron2.parar();

	}

}