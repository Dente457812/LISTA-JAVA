package ads.coding.lista.ex18;

public class AlarmeResidencial {
	private boolean estado;

	public AlarmeResidencial() {
		estado = false;

	}

	public void armar() {
		estado = true;
	}

	public void desarmar() {
		estado = false;

	}

	public void detectarEvento() {

		if (estado) {
			System.out.println("Evento detectado");
		} else {
			System.out.println("Evento não detectado, alarme desarmado");
		}

	}
}
