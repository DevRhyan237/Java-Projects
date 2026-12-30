package biblioteca;

public abstract class Arquivo {
	protected int tamanho;
	protected String nome;
	
	public Arquivo(int tamanho, String nome) {
		this.tamanho = tamanho;
		this.nome = nome;
	}

}
