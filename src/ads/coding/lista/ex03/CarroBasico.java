package ads.coding.lista.ex03;

public class CarroBasico {

	
	private int velocidadeAtual;
	private boolean ligado;

	public CarroBasico() {
		
		this.velocidadeAtual = 0;
		this.ligado = false;
	}

	public void ligar() {

		if (!ligado) {
			ligado = true;
			System.out.println("Carro ligado. ");

		} else {
			System.out.println(" Carro já está ligado. ");
		}
	}

	public void desligar() {
		if (ligado && velocidadeAtual == 0) {

			ligado = false;
			System.out.println("Carro desligado. ");

		} else if (ligado) {
			System.out.println(" Não é possivel desligar o carro em movimento. ");

		} else

		{

			System.out.println(" Carro já está desligado. ");
		}
	}

	public void acelerar() {
		if (ligado) {
			velocidadeAtual += 10;
			System.out.println("Acelerando...Velocidade:" + velocidadeAtual + " km/h");

		} else {
			System.out.println("Carro desligado. Nao é possivel acelerar. ");

		}
	}

	public void frear() {
		if (ligado && velocidadeAtual > 0) {

			velocidadeAtual -= 10;
			if (velocidadeAtual < 0) {
				velocidadeAtual = 0;
				System.out.println("Freando... velocidadeAtual : " + velocidadeAtual + "  km/h");

			}
		} else if (ligado) {
			System.out.println(" Carro já está parado . ");

		} else {
			System.out.println("Carro desligado. Nao é possivel frear.  ");

		}
	}

	public void mostrarVelocidade() {
		String estado = ligado ? "ligado" : "desligado";

		System.out.println(" Carro " + estado + " .  + velocidadeAtual: " + velocidadeAtual + " km/h");
	}

	public boolean isLigado() {
		return ligado;
	}

	public int getVelocidade() {
		return getVelocidade();
	}
}
