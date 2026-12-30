package bancocentral;

public interface OperacoesBancarias {
	public void sacar(double valor) throws SaldoInsuficienteException;
	public void depositar(double valor);
}
