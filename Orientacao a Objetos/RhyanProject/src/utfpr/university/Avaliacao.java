package utfpr.university;

public interface Avaliacao {
	public void adicionarNota(String disciplina, Double nota) throws NotaInvalidaException;;
	public double calcularMedia();
	public void mostrarBoletim(Aluno aluno);
	
}
