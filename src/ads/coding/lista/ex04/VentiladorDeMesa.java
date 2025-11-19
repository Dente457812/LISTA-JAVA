package ads.coding.lista.ex04;

public class VentiladorDeMesa {
	private boolean estado = false;
	private int velocidade = 0 ;

	public void ligar() {
		estado = true;
		System.out.println("o ventilador está ligado");

	}

	public void desligar() {
		estado = false;
		velocidade = 0;

		System.out.println("o ventilador está desligado");

	}
	public void setVelocidade(int novaVelocidade ) {
		if ( estado && novaVelocidade > 0) {
			velocidade = novaVelocidade;
			System.out.println("a velocidade foi alterada.");
			
		}else	{
			System.out.println("o ventilador está desligado, entao a velocidade nao pode ser alterada.");
		}
	
	}

}
