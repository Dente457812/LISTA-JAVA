package ads.coding.lista.ex11;

public class App {

	public static void main(String[] args) {
		ControleDeVolume volume = new ControleDeVolume();

		volume.setVolume(30);

		volume.aumentarVolume();

		volume.setVolume(120);

		volume.aumentarVolume();
		
		volume.setVolume(70);
		
		volume.diminuirVolume();
		
	}

}
