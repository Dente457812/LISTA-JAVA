package ads.coding.lista.ex08;

public class RelogioDigital {

	private int hora = 7;
	private int minuto = 30;

	public void getHorario() {
		System.out.println("Sao " + hora + ":" + minuto);

	}

	public void setHorario(int novaHora, int novoMinuto) {
		hora = novaHora;
		minuto = novoMinuto;
		System.out.println("Sao " + hora + ":" + minuto);

	}
}
