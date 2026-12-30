package utfpr.university;

public class Professor extends Pessoa {
	private String disciplina;

	public Professor(String nome, int idade, String cpf, String disciplina) {
		super(nome,idade,cpf);
		this.disciplina = disciplina;
	}
	
	@Override
	public void apresentar() {
		System.out.println("Olá! eu sou o professor " + this.nome + " da disciplina " + this.disciplina + ", prazer em conhecê-lo!");
	}
	
	public void lancarPresenca(Aluno aluno) {
		if(aluno == null) {
			System.out.println("Aluno não está presente");
		}
		System.out.println("Aluno " + aluno.nome + " está presente!");
		
	}

}
