package java_base;

public class Livro {
	String titulo;
	String autor;
	int anoPublicacao;
	String editora;
	int numPaginas;
	private boolean disponivel = true;
	private int diaEmprestimo = 0;
	
	public Livro(String titulo, String autor, int anoPublicacao, String editora, int numPaginas) {
		this.titulo = titulo;
		this.autor = autor;
		this.anoPublicacao = anoPublicacao;
		this.editora = editora;
		this.numPaginas = numPaginas;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getAnoPublicacao() {
		return anoPublicacao;
	}

	public void setAnoPublicacao(int anoPublicacao) {
		this.anoPublicacao = anoPublicacao;
	}

	public String getEditora() {
		return editora;
	}

	public void setEditora(String editora) {
		this.editora = editora;
	}

	public int getNumPaginas() {
		return numPaginas;
	}

	public void setNumPaginas(int numPaginas) {
		this.numPaginas = numPaginas;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public String getTitulo() {
		return this.titulo;
	}
	public boolean isDisponivel() { 
		return disponivel; 
	}
	public void setDisponivel(boolean disponivel){ 
		this.disponivel = disponivel; 
	}
	public int getDiaEmprestimo(){ 
		return diaEmprestimo; 
	}
	public void setDiaEmprestimo(int diaEmprestimo){ 
		this.diaEmprestimo = diaEmprestimo; 
	}

}
