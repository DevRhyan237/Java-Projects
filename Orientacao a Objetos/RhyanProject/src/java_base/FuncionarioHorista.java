package java_base;

public class FuncionarioHorista extends Funcionario{ 
	
	int creditoHorista;
	final int TETO_SALARIAL_HORISTA = 1000;
	public FuncionarioHorista(String nome, String cpf, Double salarioBase, String matricula, int horasTrabalhadas,int creditoHorista) {
		super(nome, cpf, salarioBase, matricula,horasTrabalhadas);
		this.creditoHorista = creditoHorista;
	}
	
  @Override
  	protected double calcularSalario() {
	    	 
	  	if (creditoHorista > 100 && creditoHorista < TETO_SALARIAL_HORISTA) {
	        return super.salarioBase * super.horasTrabalhadas + (creditoHorista * 10);

	    } else if (creditoHorista > 75) {
	        return super.salarioBase * super.horasTrabalhadas + (creditoHorista * 8);

	    } else if (creditoHorista > 50) {
	        return super.salarioBase * super.horasTrabalhadas + (creditoHorista * 6);

	    } else if (creditoHorista > 25) {
	        return super.salarioBase * super.horasTrabalhadas + (creditoHorista * 4);

	    } else if (creditoHorista > 0) {
	        return super.salarioBase * super.horasTrabalhadas + (creditoHorista * 2);
	    }
    	 return super.salarioBase * super.horasTrabalhadas;
    }
  
  public void imprimirDados() {
	  super.imprimirDados();
	}

}
