package ads.coding.lista.ex09;

public class PlayerDeMusica {

	private String faixa;
	private boolean tocando;
	private boolean pausada;

	public PlayerDeMusica(String faixa) {

		this.faixa = faixa;
		this.tocando = false;
		this.pausada = false;
	}

	public void tocar() {
		if (!tocando) {
			tocando = true;
			pausada = false;
			System.out.println("Tocando faixa: " + faixa);

		} else {

			System.out.println(" Faixa já está tocando");

		}
	}

	public void pausar() {
		if (tocando && !pausada) {
			pausada = true;
			System.out.println("Faixa pausada: " + faixa);

		} else if (tocando && pausada) {

			System.out.println("Faixa já está pausada.");
		} else {
			System.out.println("Não há nenhuma faixa tocando para pausar.");
		}
	}

	public void parar() {
		if (tocando) {
			tocando = false;
			pausada = false;
			System.out.println("Faixa parada: " + faixa);

		} else {
			System.out.println("Não há nenhuma faixa tocando para parar.");
		}
	}

	public void status() {
		String status;
		if (tocando) {
			if (pausada) {
				status = "pausada";

			} else {
				status = "tocando";
			}
		} else {
			status = "parada";
		}
		System.out.println("Faixa parada: " + faixa);

		System.out.println("Faixa : " + faixa + " - Status : " + status);
	}
}
