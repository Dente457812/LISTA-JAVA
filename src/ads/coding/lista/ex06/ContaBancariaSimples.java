package ads.coding.lista.ex06;

public class ContaBancariaSimples {

	private double saldo = 0;

	public void depositar(double valor) {

		if (valor > 0) {
			saldo += valor;

			System.out.println("Deposito de $ " + valor + " realizado com sucesso");
		}
	}

	public void sacar(double valor) {

		if (valor > 0 && valor <= saldo) {
			saldo -= valor;

			System.out.println("Saque de $ " + valor + " realizado com sucesso");

		} else {

			System.out.println("Voce nao tem saldo suficiente");
		}
	}

	public double getSaldo() {
		return saldo;

	}
}
