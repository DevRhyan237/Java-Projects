package biblioteca;

public abstract class Livro {
	protected String titulo;
	protected String autor;
	protected int anoPublicacao;
	protected Categoria categoriaLivro;
	protected boolean disponibilidade;
	protected int codigo;
	protected int diaEmprestimo;
	protected int diaDevolucao;
	protected double valorPago;

	public Livro(int codigo, String titulo, String autor, int anoPublicacao, Categoria categoriaLivro) {
		this.titulo = titulo;
		this.autor = autor;
		this.anoPublicacao = anoPublicacao;
		this.disponibilidade = true;
		this.categoriaLivro = categoriaLivro;
		this.codigo = codigo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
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

	public Categoria getCategoriaLivro() {
		return categoriaLivro;
	}

	public void setCategoriaLivro(Categoria categoriaLivro) {
		this.categoriaLivro = categoriaLivro;
	}

	public boolean isDisponibilidade() {
		return disponibilidade;
	}

	public void setDisponibilidade(boolean disponibilidade) {
		this.disponibilidade = disponibilidade;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public int getDiaEmprestimo() {
		return diaEmprestimo;
	}

	public void setDiaEmprestimo(int diaEmprestimo) {
		this.diaEmprestimo = diaEmprestimo;
	}

	public int getDiaDevolucao() {
		return diaDevolucao;
	}

	public void setDiaDevolucao(int diaDevolucao) {
		this.diaDevolucao = diaDevolucao;
	}
	
	public double getValorPago() {
		return valorPago;
	}

	public void setValorPago(double valorPago) {
		this.valorPago = valorPago;
	}

}
