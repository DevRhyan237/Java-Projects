package utfpr.university;
import java.util.HashMap;
import java.util.Map;

public class Aluno extends Pessoa implements Avaliacao{
	private Map <String, Double> notas;
	private int matricula;
	
	public Aluno(String nome, int idade, int matricula, String cpf) {
		super(nome,idade,cpf);
		this.notas = new HashMap<>();
		this.matricula = matricula;
	}

	@Override
	public void apresentar() {
		System.out.println("Olá! eu sou o aluno " + this.nome + ", prazer em conhecê-lo!");
	}
	
	@Override
	public void adicionarNota(String disciplina, Double nota) throws NotaInvalidaException{
		if(nota < 0 || nota > 10) {
			throw new NotaInvalidaException("Nota inválida!");
		}else {
			notas.put(disciplina, nota);
		}
	}
	
	@Override
	public void mostrarBoletim(Aluno aluno) {
		System.out.println("Aluno: " + aluno.getNome());
		for(Map.Entry<String,Double> registroNota : notas.entrySet()) {
			System.out.println("Disciplina: " + registroNota.getKey());
		    System.out.println("Nota: " + registroNota.getValue());
		}
		 System.out.println("Media total: " + calcularMedia());
	}
	
	@Override
	public double calcularMedia() {
	    double soma = 0.0;
	    for (Double nota : notas.values()) {
	        soma += nota;
	    }
	    return soma / notas.size();
	}
	
	public int getMatricula() {
		return matricula;
	}

	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}
	
	
}
