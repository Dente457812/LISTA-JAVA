package ads.coding.lista.ex06;

public class App {

	public static void main(String[] args) {

		ContaBancariaSimples conta = new ContaBancariaSimples();

		conta.depositar(1000.00);
		conta.sacar(500.00);
		conta.sacar(1100.00);

		System.out.println("Seu saldo $ " + conta.getSaldo());
	}

}
