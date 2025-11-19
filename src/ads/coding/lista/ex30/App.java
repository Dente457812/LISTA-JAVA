package ads.coding.lista.ex30;

public class App {

	public static void main(String[] args) {

		Computador notebook = new Computador();

		notebook.ligar();
		notebook.abrirPrograma("VS Code");
		System.out.println(notebook.getEstado());

		notebook.reiniciar();
		notebook.desligar();
		System.out.println(notebook.getEstado());

	}
}
