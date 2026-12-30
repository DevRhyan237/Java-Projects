package utfpr.university;
import java.util.ArrayList;
import java.util.List;

public class Turma {
	private List <Aluno> alunos;
	private Professor professor;
	
	public Turma(Professor professor) {
		this.alunos = new ArrayList<>();
		this.professor = professor;
	}
	
	public void realizarMatricula(Aluno aluno, String matricula) {
		if(aluno != null) {
			alunos.add(aluno);
			System.out.println("Aluno" + aluno + " matriculado na turma do professor " + this.professor);
		}
	}

}
