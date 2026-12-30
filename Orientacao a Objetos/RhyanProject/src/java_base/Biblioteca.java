package java_base;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
	private List<Livro> acervo;
	 private static final int PRAZO_DIAS = 7;
	 private static final double MULTA_POR_DIA = 1.50;
	 private String nome;
	 private double totalMultas;
	 
	public Biblioteca(String nome) {
		this.nome = nome;
		this.acervo = new ArrayList<Livro>();
		this.totalMultas = 0.0;
	}
	
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<Livro> getAcervo() {
		return acervo;
	}

	public double getTotalMultas() {
		return totalMultas;
	}

	public void adicionarLivro(Livro livro) {
		acervo.add(livro);
	}
	
	private Livro buscarLivro(String titulo) {
		for (Livro livro : acervo) {
			if (livro.getTitulo().equalsIgnoreCase(titulo)) {
				return livro;
			}
		}
		return null;
	}
	
	public boolean realizarEmprestimo(String titulo, int dia) {
		Livro livro = buscarLivro(titulo);

		if (livro == null) {
			System.out.println("Emprestimo negado: \"" + titulo + "\" nao existe no acervo.");
			return false;
		}
		if (!livro.isDisponivel()) {
			System.out.println("Emprestimo negado: \"" + titulo + "\" ja esta emprestado.");
			return false;
		}

		livro.setDisponivel(false);
		livro.setDiaEmprestimo(dia);
		System.out.println("Emprestimo realizado: \"" + titulo + "\" no dia " + dia + ".");
		return true;
	}
	public boolean realizarDevolucao(String titulo, int dia) {
		Livro livro = buscarLivro(titulo);

		if (livro == null) {
			System.out.println("Devolucao negada: \"" + titulo + "\" nao existe no acervo.");
			return false;
		}
		if (livro.isDisponivel()) {
			System.out.println("Devolucao negada: \"" + titulo + "\" nao esta emprestado.");
			return false;
		}

		double multa = calcularMulta(livro.getDiaEmprestimo(), dia);
		livro.setDisponivel(true);
		totalMultas += multa;

		System.out.println("Devolucao realizada: \"" + titulo + "\" no dia " + dia + ".");
		if (multa > 0) {
			System.out.printf("Multa a ser cobrada: R$ %.2f%n", multa);
		} else {
			System.out.println("Sem multa.");
		}
		return true;
	}
	private double calcularMulta(int diaEmprestimo, int diaDevolucao) {
		int diasComLivro = diaDevolucao - diaEmprestimo;
		int diasAtraso = diasComLivro - PRAZO_DIAS;

		if (diasAtraso > 0) {
			return diasAtraso * MULTA_POR_DIA ;
		}
		return 0.0;
	}
}
