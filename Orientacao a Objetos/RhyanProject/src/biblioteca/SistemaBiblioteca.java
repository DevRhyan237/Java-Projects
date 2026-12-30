package biblioteca;
import java.util.List;
import java.util.ArrayList;

public class SistemaBiblioteca {
	protected List <Livro> livros;
	protected int idPortal;
	protected double valorPago;
	
	public SistemaBiblioteca(int idPortal) {
		this.livros = new ArrayList<>();
		this.idPortal = idPortal;
	}
	
	public void cadastrarLivro(Livro livro) {
		if(livro == null) {
			System.out.println("Informe um livro!");
		}else {
			livros.add(livro);
			System.out.println("Livro cadastrado com sucesso!");
		}
	}
 
	public void emprestarLivro(Livro livro, int diaEmprestimo) throws LivroIndisponivelException{
		boolean encontrado = false;
		for(Livro l : livros) {
			if((l.getCodigo() == livro.getCodigo())) {
				encontrado = true;
				if(l.isDisponibilidade()) {
					System.out.println("Livro " + l.getTitulo() + " emprestado com sucesso!");
					l.setDisponibilidade(false);
					l.setDiaEmprestimo(diaEmprestimo);
					break;
				}else {
					throw new LivroIndisponivelException("Livro já emprestado!");
				}
			}
		}
		if(!encontrado)
			System.out.println("Livro não econtrado!");
	}
	
	public void devolverLivro(Livro livro, int diaDevolucao) throws LivroIndisponivelException{
		boolean encontrado = false;
		for(Livro l : livros) {
			if(l.getCodigo() == livro.getCodigo()) {
				encontrado = true;
				if(!l.isDisponibilidade()) {
					l.setDiaDevolucao(diaDevolucao);
					l.setValorPago(calcularMulta(l));
					l.setDisponibilidade(true);
				     System.out.println("Livro devolvido com sucesso!" );
					break;
				}else {
					throw new LivroIndisponivelException("Livro não está emprestado!");
				}
			}
			
		}
		if(!encontrado)
			System.out.println("Livro não econtrado!");
	}
		
	protected double calcularMulta(Livro livro) {
		 int diasAtraso = livro.getDiaDevolucao()
                 - livro.getDiaEmprestimo() - 7;

		 if (diasAtraso <= 0) {
			 	return 0;
		 }
		 
		 return diasAtraso * 2.50;
	}
	
	public void listarLivros() {
		for(Livro livro : livros) {
			System.out.println("Autor: " + livro.getAutor());
			System.out.println("Titulo: " + livro.getTitulo());
			System.out.println("Ano de Publicação: " + livro.getAnoPublicacao());
			System.out.println("Categoria: " + livro.getCategoriaLivro());
			System.out.println("Disponivel: " + livro.isDisponibilidade());
		}
	}

}

