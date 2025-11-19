package ads.coding.lista.ex29;

public class TanqueDeAgua {
	private int nivel;
	private int limiteMin;
	private int limiteMax;

	public TanqueDeAgua() {
		nivel = 11;
		limiteMin = 0;
		limiteMax = 500;

	}

	public void encher(int qtdLitros) {
		if (qtdLitros > 0) {
			nivel = Math.min(limiteMax, qtdLitros + nivel);
		}

	}

	public void esvaziar(int qtdLitros) {
		if (qtdLitros > 0) {
			nivel = Math.max(limiteMin, nivel - qtdLitros);
			if (nivel == limiteMin) {
				System.out.println("Tanque vazio,impossivel esvaziar mais");
			}

		}

	}

	public int getNivel() {
		return nivel;
	}
}
