package ads.coding.lista.ex16;

public class Impressora {
	private int papel;
	private int tinta;

	public Impressora() {

		papel = 500;
		tinta = 100;

	}

	public void reabastecerPapel(int qtdPapel) {
		papel += qtdPapel;

	}

	public void reabastecerTinta(int qtdTinta) {
		tinta += qtdTinta;
	}

	public String getInsumos() {
		return "papel :" + papel + ", tinta:  " + tinta;

	}

	public void imprimir(int paginas) {
		if (papel >= paginas && tinta >= paginas) {
			papel -= paginas;
			tinta -= paginas;
			System.out.println(paginas + " paginas impressas");

		} else {
			System.out.println("Nao tem nem papel nem tinta suficientes");

		}
	}
}