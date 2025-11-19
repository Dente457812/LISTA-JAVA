package ads.coding.lista.ex28;

public class SensorDePresenca {

	private boolean estado;

	public SensorDePresenca() {
		this.estado = true;

	}

	public void ativar() {
		estado = true;

	}

	public void desativar() {
		estado = false;

	}

	public void detectar() {
		if (estado) {
			System.out.println("presenca detectada");

		} else {

			System.out.println("Sensor desativado, nada detectado");
		}
	}
}