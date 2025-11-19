package ads.coding.lista.ex03;

public class App {

	public static void main(String[] args) {
		
		System.out.println("=== demonstracao carro basico ===\n");

		System.out.println("--- Carro 1: uso normal---");

		CarroBasico carro1 = new CarroBasico();

		carro1.mostrarVelocidade();
		carro1.ligar();
		carro1.acelerar();
		carro1.acelerar();
		carro1.mostrarVelocidade();
		carro1.frear();
		carro1.frear();
		carro1.desligar();
		carro1.mostrarVelocidade();

		System.out.println();
		
		System.out.println("---Carro 2 : Tentativas inválidas ---");

		CarroBasico carro2 = new CarroBasico();
		
		carro2.mostrarVelocidade();
		carro2.acelerar();
		carro2.frear();
		carro2.ligar();
		carro2.frear();
		carro2.acelerar();
		carro2.acelerar();
		carro2.desligar();
		carro2.mostrarVelocidade();
		carro2.frear();
		carro2.frear();
		carro2.desligar();
		carro2.mostrarVelocidade();

		System.out.println("\n=== fim demonstracao ===");
	}

}
