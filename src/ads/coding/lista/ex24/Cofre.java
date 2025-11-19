package ads.coding.lista.ex24;

public class Cofre {
	private String senha;
	private boolean estado;

	public Cofre(String senhaCofre) {
		this.estado = false;
		this.senha = senhaCofre;

	}

	public void abrir(String senhaDigitada) {
		if (senhaDigitada == senha) {
			estado = true;
			System.out.println("Cofre aberto");
		} else {
			System.out.println("Senha inválida");
		}

	}

	public void fechar() {
		estado = false;
	}

	public void alterarSenha(String novaSenha) {
		if (estado) {
			senha = novaSenha;
			System.out.println("Senha alterada");

		} else {
			System.out.println("Abra o cofre para alterar a senha");
		}

	}
}
