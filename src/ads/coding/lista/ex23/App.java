package ads.coding.lista.ex23;

public class App {

	public static void main(String[] args) {

		Geladeira geladeira = new Geladeira();
		System.out.println(geladeira.getEstado());

		geladeira.abrir();
		System.out.println(geladeira.getEstado());

		geladeira.fechar();
		System.out.println(geladeira.getEstado());
	}
}
