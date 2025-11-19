package ads.coding.lista.ex20;

public class Liquidificador {
	private boolean estado;
	private int velocidade;

	public Liquidificador() {
		estado = false;
		velocidade = 0;

	}

	public void ligar() {
		estado = true;

	}

	public void desligar() {
		estado = false;
		velocidade = 0;

	}

	public void setVelocidade(int novaVelocidade) {
		if (estado && novaVelocidade > 0 && velocidade <= 12) {
			velocidade = novaVelocidade;
		}

	}

	public String getEstado() {
		return estado ? "Liquidificador ligado na velocidade: " + velocidade : "Liquidificador desligado";
	}
}
