package ads.coding.lista.ex09;

public class App {

	public static void main(String[] args) {
		PlayerDeMusica player1 = new PlayerDeMusica("Águas de março - Tom Jobim");
		PlayerDeMusica player2 = new PlayerDeMusica("Meu caro amigo - Chico Buarque");

		player1.status();
		player1.tocar();
		player1.pausar();
		player1.parar();

		System.out.println();

		player2.status();
		player2.tocar();
		player2.pausar();
		player2.parar();

		System.out.println();

	}

}
