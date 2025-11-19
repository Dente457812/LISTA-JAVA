package ads.coding.lista.ex05;

public class TelevisaoSimples {
	private boolean estado = false;
	private int volume = 18;
	private double canal = 9.1;

	public void ligar() {
		estado = true;
		System.out.println("TV ligada");
	}

	public void desligar() {
		estado = false;
		System.out.println("TV desligada");
	}

	public void setCanal(double novoCanal) {
		if (estado && novoCanal > 0) {
			canal = novoCanal;
			System.out.println("canal alterado");

		} else {
			System.out.println("canal não alterado");
		}

	}

	public void setVolume(int novoVolume) {
		if (estado && novoVolume > 0) {
			volume = novoVolume;
			System.out.println("volume alterado");

		} else {
			System.out.println("volume não alterado");
		}

	}

}
