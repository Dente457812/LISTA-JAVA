package ads.coding.lista.ex02;

public class App {

	public static void main(String[] args) {
		
		PortaComTranca porta = new PortaComTranca();
		     
		     porta.portaFechada = false;
		     porta.trancarFechadura();
		     
		     porta.fechaduraDestrancada = true;
		     porta.abrirPorta();
		     
		     porta.portaFechada = true;
		     porta.trancarFechadura();
		     
		     porta.fechaduraDestrancada = false;
		     porta.abrirPorta();
	}

}
