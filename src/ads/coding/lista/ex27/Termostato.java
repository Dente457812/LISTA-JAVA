package ads.coding.lista.ex27;

public class Termostato {

	private int temperatura;

	public Termostato(int temperatura) {
		this.temperatura = temperatura;

	}

	public void setTemperatura(int novaTemperatura) {
		int temperaturaDesejada = novaTemperatura;
		if (novaTemperatura > temperatura) {
			System.out.println("Temperatura aumentando em " + novaTemperatura + "ºC");

			System.out.println("Nova Temperatura   " + temperaturaDesejada + "ºC");

		} else if (novaTemperatura < temperatura) {
			System.out.println("Temperatura diminuindo em " + novaTemperatura + "ºC");

			System.out.println("Nova Temperatura   " + temperaturaDesejada+ "ºC");

		} 
	}
}
