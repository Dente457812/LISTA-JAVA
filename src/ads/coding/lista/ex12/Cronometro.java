package ads.coding.lista.ex12;

public class Cronometro {
	private boolean estado = false;
	private int tempoDecorrido = 0;

	public void iniciar() {
		estado = true;
		System.out.println("Cronometro ligado");

	}

	public void parar() {
		estado = false;
		System.out.println("Cronometro parado");

	}

	public void zerar() {
		tempoDecorrido = 0;
		estado = false;
		System.out.println("Cronometro zerado");

	}

	public void setTempo(int tempo) {
		if (estado) {
			tempoDecorrido += tempo;

			System.out.println("Tempo de   " + tempo + "  segundos adicionado ao cronometro");

		} else {
			System.out.println("Tempo não pode ser adicionado");

		}

	}

	public int getTempoDecorrido() {
		System.out.println("Tempo : " + tempoDecorrido);
		return tempoDecorrido;

	}
}
