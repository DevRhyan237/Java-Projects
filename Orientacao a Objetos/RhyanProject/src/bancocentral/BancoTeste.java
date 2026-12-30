package bancocentral;

public class BancoTeste {

	public static void main(String[] args) throws SaldoInsuficienteException{
		Conta conta = null;
		int op = 1;
		switch(op) {
			case 0: 
				conta = new ContaPoupanca("João","023-233-423-47","AHD5623D");
				conta.depositar(1500.0);
				conta.sacar(1000.0);
				break;
			case 1:
				conta = new ContaCorrente("Maria","021-243-453-86","HFKASy7");
				conta.depositar(2500.0);
				conta.sacar(500.0);
				break;
			default:
				System.out.println("Operação Inexistente!");
				break;
		}
	}

}
