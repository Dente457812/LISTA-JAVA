package ads.coding.lista.ex14;

public class BateriaDeCelular {

	private int nivel;

	public BateriaDeCelular() {
		nivel = 100;

	}

	public int getNivel() {
		
		return nivel;
	}

	public void carregar(int novoNivel) {
		if (novoNivel > 0) {
			nivel = Math.min(100, nivel + novoNivel);

		}

	}

	public void consumir(int novoNivel) {

		if (novoNivel > 0) {
			nivel = Math.max(0, nivel - novoNivel);

		}
	}
}
