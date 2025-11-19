package ads.coding.lista.ex25;

public class CaixaDeSom {
	private boolean estado;
	private int volume;
	private boolean modoMudo;

	public CaixaDeSom() {
		estado = false;
		volume = 0;
		modoMudo = false;
	}

	public void ligar() {
		estado = true;

	}

	public void desligar() {
		estado = false;

	}

	public void setVolume(int novoVolume) {
		if (estado && novoVolume > 0) {
			volume = novoVolume;
		}

	}

	public void setmodoMudo(boolean novoModoMudo) {
		modoMudo = novoModoMudo;

	}

	public String getEstado() {
		return "estado: " + (estado ? "ligado" : "desligado") + "  volume: " + volume + " estado  modo Mudo: "
				+ (modoMudo ? "ativado" : "desativado");

	}
}
