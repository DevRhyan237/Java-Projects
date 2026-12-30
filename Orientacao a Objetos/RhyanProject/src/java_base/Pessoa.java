package java_base;

public class Pessoa {

	String nome;
	String sexo;
	String cpf;
	Double altura;
	Double peso;
    boolean andar, correr, falar, dormir;
    
	public void andar() {
		System.out.println(nome + " está andando");
	}
	
	public void correr() {
		System.out.println(nome + " está correndo");
	}
	
	public void falar() {
		System.out.println(nome + " está falando");
	}
	public void dormir() {
		System.out.println(nome + " está dormindo");
	}

}
