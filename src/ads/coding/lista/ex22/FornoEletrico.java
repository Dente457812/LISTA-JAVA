package ads.coding.lista.ex22;

public class FornoEletrico {

	private boolean estado;
	private int temperatura;

	public FornoEletrico(boolean estado, int temperatura) {
		this.estado = estado;
		this.temperatura = temperatura;

	}

	public void ligar() {
		estado = true;

	}

	public void desligar() {
		estado = false;
		temperatura = 0;

	}

	public void setTemperatura(int novaTemp) {
		if (novaTemp > 0 && estado) {
			temperatura = novaTemp;

		} else {
			System.out.println("Atemperatura nao pode ser mudada porque o forno está desligado");
		}

	}

	public String getEstado() {
		return "o forno está : " + (estado ? "ligado" : "desligado") + "  temperatura : " + temperatura + "ºC";
	}
}
