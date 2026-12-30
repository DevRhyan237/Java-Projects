package java_base;

public class FuncionarioClt extends Funcionario {
	int creditoClt;
	final int TETO_SALARIAL_CLT = 500;
	public FuncionarioClt(String nome, String cpf, Double salarioBase, String matricula, int horasTrabalhadas,int creditoClt) {
		super(nome, cpf, salarioBase, matricula, horasTrabalhadas);
	}
	
  @Override
  	protected double calcularSalario() {
		if (creditoClt > 100 && creditoClt < TETO_SALARIAL_CLT) {
	        return super.salarioBase * super.horasTrabalhadas + (creditoClt * 5);

	    } else if (creditoClt > 75) {
	        return super.salarioBase * super.horasTrabalhadas + (creditoClt * 4);

	    } else if (creditoClt > 50) {
	        return super.salarioBase * super.horasTrabalhadas + (creditoClt * 3);

	    } else if (creditoClt > 25) {
	        return super.salarioBase * super.horasTrabalhadas + (creditoClt * 2);

	    } else if (creditoClt > 0) {
	        return super.salarioBase * super.horasTrabalhadas + (creditoClt * 1);
	    }
    	 return super.salarioBase * super.horasTrabalhadas;
    }
  
  public void imprimirDados() {
	  super.imprimirDados();
	}

}
