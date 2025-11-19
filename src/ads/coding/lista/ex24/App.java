package ads.coding.lista.ex24;

public class App {

	public static void main(String[] args) {
		
	 Cofre cofre = new Cofre("Clara123");
	 
	 System.out.println("1. abrir cofre");
	 cofre.abrir("Clara123");
	 
	 System.out.println(" 2. fechar cofre");
	 cofre.fechar();
	 
	 System.out.println("3 . alterar senha com cofre fechado"); 
		cofre.alterarSenha("Dente45@");

		System.out.println(" 4. abrir cofre com senha incorreta");
		cofre.abrir("Cel123");

		System.out.println(" 5. abrir cofre com senha correta");
		cofre.abrir("Clara123");

		System.out.println(" 6. alterar senha com cofre aberto");
		cofre.alterarSenha("Dente45@");
		

	}

}
