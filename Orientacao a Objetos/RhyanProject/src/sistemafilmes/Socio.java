package sistemafilmes;

public class Socio extends Cliente{
	private String cpf;
	public Socio(String nome, String dataNascimento, String telefone, String cpf) {
		super(nome, dataNascimento, telefone);
		this.cpf = cpf;
	}
}
