package ads.coding.lista.ex19;

public class App {

	public static void main(String[] args) {
		Torneira torneira1 = new Torneira();
		Torneira torneira2 = new Torneira();

		torneira1.abrir();
		torneira1.setIntensidade(2);
		System.out.println(torneira1.getFluxo());

		torneira2.abrir();
		torneira2.setIntensidade(1);
		System.out.println(torneira2.getFluxo());

		torneira2.fechar();

		System.out.println(torneira2.getFluxo());

	}

}
