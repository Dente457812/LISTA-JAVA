package ads.coding.lista.ex15;

public class Semaforo {
	private String estado;

	public Semaforo() {
		estado = "vermelho";

	}

	public void alterarEstado() {
		if (estado == "vermelho") {
			estado = "verde";

		} else if (estado == "verde") {
			estado = "amarelo";

		} else if (estado == "amarelo") {
			estado = "vermelho";
		}
	}

	public String getEstado() {
		return estado;
	}
}
