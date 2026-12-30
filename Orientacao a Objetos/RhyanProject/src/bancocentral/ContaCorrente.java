package bancocentral;

public class ContaCorrente extends Conta{
	
	public ContaCorrente(String nome, String cpf, String senha) {
		super(nome, cpf, senha);
	}
	
	@Override
	public Double calcularRendimento(double valor){
		return super.getSaldo() * 0.005;
	}
}
