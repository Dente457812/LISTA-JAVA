package ads.coding.lista.ex01;

public class App {

	public static void main(String[] args) {

		LampadaInteligente lampada1 = new LampadaInteligente();
		LampadaInteligente lampada2 = new LampadaInteligente();

		lampada1.ligar();
		lampada1.setModo("Leitura");

		lampada2.ligar();
		lampada2.setModo("Relax");

		System.out.println("Lampada 1: " + lampada1.getEstado());

		System.out.println("Lampada 2: " + lampada2.getEstado());

		lampada1.desligar();
		lampada2.setModo("Normal");

		System.out.println("\nApós alterações: ");

		System.out.println("Lampada 1 : " + lampada1.getEstado());

		System.out.println("Lampada 2 : " + lampada2.getEstado());
	}

}
