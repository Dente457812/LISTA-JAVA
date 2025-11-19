package ads.coding.lista.ex13;

public class MaquinaDeCafe {
	private int saldo;

	public void prepararLatte() {
		if (saldo >= 15) {
			saldo -= 15;
			System.out.println("Latte preparado ");

		} else {
			System.out.println("Saldo insuficiente");
		}
	}

	public void prepararCafe() {
		if (saldo >= 10) {
			saldo -= 10;
			System.out.println("Café preparado ");

		} else {
			System.out.println("Saldo insuficiente");
		}
	}

	public void prepararCha() {
		if (saldo >= 8) {
			saldo -= 8;
			System.out.println("Cha preparado ");

		} else {
			System.out.println("Saldo insuficiente");
		}
	}

	public void setSaldo(int deposito) {
		saldo += deposito;

		System.out.println("Deposito realizado com sucesso");

	}

	public int getSaldo() {
		System.out.println("Seu saldo é : " + saldo);
		return saldo;
	}
}
