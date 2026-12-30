package utfpr.university;

public class UtfprTeste {

	public static void main(String[] args) throws IllegalArgumentException{
		Pessoa pessoa1 = null;
		int op = 1;
		Double mediaFinal;
		switch (op) {
			case 0: 
				try {
					pessoa1 = new Aluno("Jucas",15,1223,"021-324-232-2");
					if(pessoa1 != null) {
						pessoa1.apresentar();
						pessoa1.mostrarIdade();
					}
					if(pessoa1 instanceof Aluno a) {
						a.adicionarNota("Algoritmos",7.5);
						a.adicionarNota("ED1",8.4);
						mediaFinal = a.calcularMedia();
						System.out.println("Media final: " + mediaFinal);
					}
				}catch(NotaInvalidaException e) {
					  System.out.println(e.getMessage());
				}
				break;
			case 1:
				pessoa1 = new Professor("José",32,"041-324-242-3","Algoritmos");
				if(pessoa1 != null) {
					pessoa1.apresentar();
					pessoa1.mostrarIdade();
				}
				if(pessoa1 instanceof Professor p) {
					p.lancarPresenca(new Aluno("Lucas",12,12422,"021-324-232-2"));
				}
				break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + op);
			}

	}

}
