package utfpr.university;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SistemaUtfpr {
	private List<Aluno> alunos;
	
	public SistemaUtfpr(int id) {
		this.alunos = new ArrayList<>();
	}
	
	public void matricularAluno(Aluno aluno) {
		alunos.add(aluno);
	    System.out.println("Aluno: " + aluno.getNome() + " matriculado com sucesso!");
	    System.out.println("Matricula: " + aluno.getMatricula() + "registrado com sucesso no sistema acadêmico!");
	}
	
	public void registrarDocumentos(Aluno aluno, int matricula) {
		System.out.println("Aluno: " + aluno.getNome());
		System.out.println("Matricula: " + matricula);
	}
	
	public void compararMatricula(Aluno aluno) {
		Random random = new Random();
		int newMatricula = random.nextInt();
		for(Aluno a : alunos) {
			if((a != aluno) && a.getMatricula() == aluno.getMatricula()) {
				aluno.setMatricula(newMatricula);
			}
		}
		System.out.println("Matricula conferida!");
	}

}
