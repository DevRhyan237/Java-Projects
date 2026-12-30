package bancocentral;

public class ContaPoupanca extends Conta{
	
	public ContaPoupanca(String nome, String cpf, String senha) {
		super(nome,cpf,senha);
	}
	
	@Override
	public Double calcularRendimento(double valor){
		return super.getSaldo() * 0.008;
	}
}


