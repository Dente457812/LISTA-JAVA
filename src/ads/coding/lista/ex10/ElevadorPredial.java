package ads.coding.lista.ex10;

public class ElevadorPredial {
	private int andarAtual;
	private final int terreo;
	private final int topo;

	public ElevadorPredial(int terreo, int topo) {
		this.terreo = terreo;
		this.topo = topo;
		this.andarAtual = terreo;
	}

	public void subir() {
		if (andarAtual < topo) {
			andarAtual++;
			System.out.println("Elevador subiu para o andar : " + andarAtual);

		} else {
			System.out.println("Não é possível subir.Elevador já está no topo ( andar " + topo + ").");
		}
	}

	public void descer() {
		if (andarAtual > terreo) {
			andarAtual--;
			System.out.println("Elevador desceu para o andar : " + andarAtual);

		} else {
			System.out.println("Não é possível descer.Elevador já está no terreo ( andar " + terreo + terreo + ").");
		}
	}

	public int getAndarAtual() {
		return andarAtual;
	}
}
