package java_base;

public class PessoaTeste {

	public static void main(String[] args) {
		Pessoa pessoa1 = new Pessoa();
		
		pessoa1.nome = "João";
		pessoa1.sexo = "Masculino";
		pessoa1.cpf = "062.246.242-42";
		pessoa1.peso = 75.5;
		pessoa1.altura = 1.85;
		
		System.out.println("=-=-=-=-=");
		System.out.println("Pessoa 1:");
		System.out.println("=-=-=-=-=");
		System.out.println("Nome: " + pessoa1.nome);
		System.out.println("Sexo: " + pessoa1.sexo);
		System.out.println("Cpf: " + pessoa1.cpf);
		System.out.println("Peso: " + pessoa1.peso);
		System.out.println("Altura: " + pessoa1.altura);
		
		pessoa1.andar = true;
	    pessoa1.correr = false;
	    pessoa1.falar = false;
	    pessoa1.dormir = false;
	    
	    if(pessoa1.andar == true) {
	    	 pessoa1.andar();
	    }
	    if(pessoa1.correr == true) {
	    	 pessoa1.correr();
	    }
	    if(pessoa1.falar == true) {
	    	 pessoa1.falar();
	    }
	    if(pessoa1.dormir == true) {
	    	 pessoa1.dormir();
	    }
		
	}

}
