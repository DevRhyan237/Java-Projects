package java_base;

public class Gerente extends Funcionario{
	
	public Gerente(String nome, String cpf, Double salarioBase, String matricula) {
		super(nome, cpf, salarioBase, matricula);
	}
	
  @Override
  	protected double calcularSalario() {
	  	return super.salarioBase + 0.2*2500;
    }

  public void imprimirDados() {
	  super.imprimirDados();
	}
}
