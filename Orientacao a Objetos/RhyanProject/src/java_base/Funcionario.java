package java_base;

public abstract class Funcionario {
	
	protected String nome;
	protected String cpf;
	protected String matricula;
	protected Double salarioBase;
	protected int horasTrabalhadas;
	
	public Funcionario(String nome, String cpf, Double salarioBase, String matricula, int horasTrabalhadas){
		this.nome = nome;
		this.cpf = cpf;
		this.matricula = matricula;
		this.horasTrabalhadas = horasTrabalhadas;
		this.salarioBase = salarioBase;
	}
	
	protected abstract double calcularSalario();
	
	public void imprimirDados() {
		System.out.println("nome: " + this.nome);
		System.out.println("cpf: " + this.cpf);
		System.out.println("salario: " + calcularSalario());
	
	}
}
