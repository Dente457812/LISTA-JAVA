package ads.coding.lista.ex16;

public class App {

	public static void main(String[] args) {
		Impressora imp = new Impressora();

		imp.imprimir(200);
		imp.reabastecerTinta(100);
		imp.imprimir(200);

		imp.reabastecerPapel(100);

		System.out.println(imp.getInsumos());
	}

}