package utfpr.university;

public abstract class Pessoa {
	protected String nome;
	protected int idade;
	protected String cpf;
	
	public Pessoa(String nome, int idade, String cpf) {
		this.nome = nome;
		this.idade = idade;
		this.cpf = cpf;
	}
	
    public abstract void apresentar();
	
	public void mostrarIdade() {
		System.out.println("Tenho " + this.idade + " anos");
	}
	
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

}
