
package ads.coding.lista.ex01;

public class LampadaInteligente {

	private boolean estado;
	private String modo;

	public LampadaInteligente() {
		estado = false;
		modo = "normal";

	}

	public void ligar() {
		estado = true;

	}

	public void desligar() {
		estado = false;

	}

	public void setModo(String novoModo) {
		if (estado) {
			modo = novoModo;

		} else {
			System.out.println("Você nao pode mudar o modo porque a lampada não está ligada.");
		}

	}

	public String getEstado() {
		return estado ? "Lampada Ligada no modo: " + modo : "Desligada";

	}
}
