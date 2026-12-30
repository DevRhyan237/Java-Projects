package sistema_usuario;

public abstract class Usuario {
	private String nome;
	private String senha;

	public Usuario(String nome, String senha) {
		this.nome = nome;
		this.senha = senha;
	}
	
	public void realizarLogin(String nome, String senha) throws NomeUsuarioExcecao, SenhaUsuarioExcecao{
		if(!this.nome.equals(nome)) {
			throw new NomeUsuarioExcecao("Nome não encontrado");
		}else if(!this.senha.equals(senha)) {
			throw new SenhaUsuarioExcecao("Senha não encontrada");
		}
		System.out.println("Login realizado com sucesso!");
	}
	
	public void alterarSenha(String nome, String senha, String novaSenha, String novaSenhaConfirmada) throws NomeUsuarioExcecao, SenhaUsuarioExcecao, ConfirmacaoSenhaExcecao{
		if(!this.nome.equals(nome)) {
			throw new NomeUsuarioExcecao("Nome não encontrado no sistema!");
		}else if(!this.senha.equals(senha)) {
			throw new SenhaUsuarioExcecao("Senha não encontrada no sistema!");
		}
		else if(this.senha.equals(novaSenha)) {
			throw new SenhaUsuarioExcecao("Senha já existe no sistema!");
		}else if(!novaSenha.equals(novaSenhaConfirmada)){
	    	throw new ConfirmacaoSenhaExcecao("Por Favor, confirme a sua nova senha!");
		}
		this.senha = novaSenha;
		System.out.println("Senha alterada com sucesso!");
	}
}
