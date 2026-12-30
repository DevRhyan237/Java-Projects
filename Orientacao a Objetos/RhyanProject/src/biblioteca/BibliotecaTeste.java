package biblioteca;

public class BibliotecaTeste {

	public static void main(String[] args) throws Exception{
		Livro livro = new LivroFisico(123,"Senhor dos aneis", "Tolkien", 1930, "sala3","conservado", Categoria.FICCAO);
		Livro livro2 = new LivroFisico(456,"A chegada", "James P Sulivan", 1945,"sala2","conservado", Categoria.FICCAO);
		SistemaBiblioteca biblioteca = new SistemaBiblioteca(324);
		biblioteca.cadastrarLivro(livro);
		biblioteca.cadastrarLivro(livro2);
		biblioteca.emprestarLivro(livro2, 10);
		biblioteca.devolverLivro(livro2, 20);
		biblioteca.listarLivros();
	}

}
