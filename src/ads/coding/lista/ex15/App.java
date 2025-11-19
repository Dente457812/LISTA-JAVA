package ads.coding.lista.ex15;

public class App {

	public static void main(String[] args) {

		Semaforo sem1 = new Semaforo();
		Semaforo sem2 = new Semaforo();

		sem1.alterarEstado();
		System.out.println("sem1:  " + sem1.getEstado());

		sem1.alterarEstado();
		System.out.println("sem1:  " + sem1.getEstado());

		sem1.alterarEstado();
		System.out.println("sem1:  " + sem1.getEstado());

		sem2.alterarEstado();
		System.out.println("sem2:  " + sem2.getEstado());

		sem2.alterarEstado();
		System.out.println("sem2:  " + sem2.getEstado());

	}

}
