package biblioteca;

public class LivroDigital extends Livro{
	private Arquivo arquivo;
	private String link;
	
	public LivroDigital(int codigo, String titulo, String autor, int anoPublicacao, String link, Categoria categoriaLivro, Arquivo arquivo) {
		super(codigo,titulo,autor,anoPublicacao,categoriaLivro);
		this.arquivo = arquivo;
		this.link = link;
	}

}
