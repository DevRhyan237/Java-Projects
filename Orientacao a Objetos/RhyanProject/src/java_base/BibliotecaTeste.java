package java_base;

public class BibliotecaTeste {

	public static void main(String[] args) {
		Biblioteca biblioteca = new Biblioteca("Biblioteca UTFPR");

		biblioteca.adicionarLivro(new Livro("Dom Casmurro", "Machado de Assis", 1899, "Garnier", 256));
		biblioteca.adicionarLivro(new Livro("O Cortico", "Aluisio Azevedo", 1890, "Garnier", 280));
		biblioteca.adicionarLivro(new Livro("Java: Como Programar", "Paul Deitel", 2017, "Pearson", 968));

		System.out.println("=== Emprestimos ===");
		biblioteca.realizarEmprestimo("Dom Casmurro", 5);
		biblioteca.realizarEmprestimo("Dom Casmurro", 6);      // ja emprestado
		biblioteca.realizarEmprestimo("Livro Inexistente", 6); // nao existe
		biblioteca.realizarEmprestimo("O Cortico", 1);

		System.out.println("\n=== Devolucoes ===");
		biblioteca.realizarDevolucao("Dom Casmurro", 11);      // 6 dias: sem multa
		biblioteca.realizarDevolucao("O Cortico", 12);         // 11 dias: 4 de atraso = R$ 6,00
		biblioteca.realizarDevolucao("Java: Como Programar", 15); // nao estava emprestado

		System.out.printf("%nTotal de multas: R$ %.2f%n", biblioteca.getTotalMultas());
	}
}