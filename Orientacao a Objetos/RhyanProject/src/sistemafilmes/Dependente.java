package sistemafilmes;

public class Dependente extends Cliente{
	private Socio socio;
	public Dependente(String nome, String dataNascimento, String telefone, Socio socio) {
		super(nome, dataNascimento, telefone);
		this.socio = socio;
	}

}
