package ads.coding.lista.ex04;

public class App {

	public static void main(String[] args) {
		
		VentiladorDeMesa ventilador = new VentiladorDeMesa();
		ventilador.ligar();
		ventilador.desligar();
		ventilador.setVelocidade(1);
		
		ventilador.ligar();
		ventilador.setVelocidade(1);
	    
	}
}
