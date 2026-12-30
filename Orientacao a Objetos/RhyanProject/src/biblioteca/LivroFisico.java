package biblioteca;

public class LivroFisico extends Livro{
	private String localizacao;
	private String estadoConservativo;
	
	public LivroFisico(int codigo, String titulo, String autor, int anoPublicacao, String localizacao, String estadoConservativo, Categoria categoriaLivro) {
		super(codigo,titulo,autor,anoPublicacao,categoriaLivro);
		this.localizacao = localizacao;
		this.estadoConservativo = estadoConservativo;
	}

}
