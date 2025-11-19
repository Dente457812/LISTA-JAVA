package ads.coding.lista.ex11;

public class ControleDeVolume {

	private int volumeMaximo = 100;
	private int volumeMinimo = 0;
	private int volume;

	public void aumentarVolume() {

		if (volume < volumeMaximo) {
			volume++;

		} else {
			System.out.println("Já está no volume máximo ");

		}

	}

	public void diminuirVolume() {

		if (volume > volumeMinimo) {
			volume--;

		} else {
			System.out.println("Já está no volume mínimo ");

		}

	}

	public void setVolume(int novoVolume) {
		volume = novoVolume;
		System.out.println("O volume foi alterado");  
	}
}
