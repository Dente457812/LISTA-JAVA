package ads.coding.lista.ex19;

public class Torneira {

	private int intensidade;

	private boolean estado;

	public Torneira() {
		intensidade = 0;
		estado = false;

	}

	public void abrir() {
		estado = true;

	}

	public void fechar() {
		estado = false;
		intensidade = 0;
	}

	public void setIntensidade(int novaIntensidade) {
		if (novaIntensidade > 0 && estado && intensidade <= 3) {
			intensidade = novaIntensidade;
		}

	}

	public String getFluxo() {
		return estado ? "Torneira aberta com intensidade : " + intensidade : "a torneira está fechada";
	}
}
