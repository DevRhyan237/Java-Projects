package bancocentral;

public abstract class Conta implements OperacoesBancarias{
	protected String nome;
	protected String cpf;
	protected String senha;
	protected Double saldo = 10000.0;
	protected static int totalContas = 0;
	
	public Conta(String nome, String cpf, String senha) {
		this.nome = nome;
		this.cpf = cpf;
		this.senha = senha;
		totalContas++;
	}
	
	public abstract Double calcularRendimento(double valor);
	
	public void sacar(double valor) throws SaldoInsuficienteException{
		double totalSaque = 0;
		if(valor <= 0) {
			throw new IllegalArgumentException("O valor do saque deve ser maior que zero!");
		}
		if(this.saldo < valor) {
			throw new SaldoInsuficienteException("Saldo Insuficiente!");
		}
		totalSaque = this.saldo - valor;
		this.saldo = totalSaque;
		System.out.println("Valor Restante após Saque : R$" + totalSaque);	
	}
	
	public void depositar (double valor){
		double totalDeposito = 0;
		if(valor > 0) {
			totalDeposito = valor + this.saldo;
			this.saldo = totalDeposito;
			System.out.println("Valor Total após Deposito : R$ " + totalDeposito);
		}else {
			System.out.println("Valor Negativo!");
		}
	}
	
	public void exibirContas(Conta conta) {
		System.out.println("Conta: " + conta.getNome());
		System.out.println("Cpf: " + conta.getCpf());
		System.out.println("Senha: ***** ");
		System.out.println("Saldo: " + conta.getSaldo());
		System.out.println("Total de contas no sistema: " + Conta.totalContas);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public Double getSaldo() {
		return saldo;
	}

	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}
	
}
