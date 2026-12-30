package java_base;

public class FuncionarioTeste {

	public static void main(String[] args) {
		
		Funcionario funcionario1 = null;
		
		int op = 2;
		switch (op) {
			case 1: 
				funcionario1 = new FuncionarioHorista("Ana", "074.723-4", 5000.00,"02-12-2002",50,12);
				break;
			case 2:
				funcionario1 = new FuncionarioClt("João", "023.234-2", 2500.00, "03-02-2015", 12,40);
				break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + op);
		}
		
		funcionario1.imprimirDados();
	}

}
