package ads.coding.lista.ex23;

public class Geladeira {
	private int temperatura;
	private boolean porta;

	public Geladeira() {
		porta = false;
		temperatura = 4;

	}

	public void abrir() {
		porta = true;

	}

	public void fechar() {
		porta = false;

	}

	public String getEstado() {
		String status = "temperatura: " + temperatura + "ºC";
		if (porta) {
			status += "\n porta aberta, temperatura subindo";
		} else {

			status += "\n porta fechada";
		}
		return status;
	}
}
