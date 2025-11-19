package ads.coding.lista.ex10;

public class App {

	public static void main(String[] args) {
		System.out.println("===Demonstração Elevador Predial ===\n");

		ElevadorPredial elevador = new ElevadorPredial(0, 12);

		System.out.println("Andar atual: " + elevador.getAndarAtual());

		elevador.descer();
		for (int i = 0; i < 13; i++) {
			elevador.subir();

			elevador.subir();
		}
		for (int i = 0; i < 13; i++) {
			elevador.descer();
		}
		elevador.descer();

	}

}
