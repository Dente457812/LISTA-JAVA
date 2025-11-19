package ads.coding.lista.ex17;

public class Bicicleta {
	private int marcha;
	private int pedaladas;

	public Bicicleta() {

		marcha = 1;
		pedaladas = 0;

	}

	public void aumentarMarcha() {
		marcha++;
	}

	public void diminuirMarcha() {
		if (marcha > 1) {
			marcha--;

		}

	}

	public void pedalar(int qtdPedalada) {
		pedaladas += qtdPedalada;

	}

	public String getEstado() {
		return "marcha : " + marcha +  "  pedaladas: " + pedaladas;

	}
}
