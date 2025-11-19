package ads.coding.lista.ex30;

public class Computador {
	private boolean estado;
	private String programa;

	public Computador() {
		estado = false;
		programa = "nenhum";

	}

	public void ligar() {
		estado = true;
	}

	public void desligar() {
		estado = false;
		programa = "nenhum";
	}

	public void reiniciar() {
		if (estado) {
			System.out.println("Computador reiniciando...");
			System.out.println("Computador ligado");

		}

	}

	public void abrirPrograma(String nomePrograma) {
		if (estado) {
			programa = nomePrograma;
			System.out.println("Abrindo programa " + programa);
		}

	}

	public String getEstado() {
		return "Computador " + (estado ? "ligado" : "desligado") + " Programa " + programa + " aberto";
	}
}
