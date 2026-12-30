package sistemafilmes;

import java.util.List;
import java.util.ArrayList;

public abstract class Cliente {
	protected String nome;
	protected String dataNascimento;
	protected String telefone;
	protected Endereco endereco;
	List <Filme> filme;
	
	public Cliente(String nome, String dataNascimento, String telefone) {
		this.nome = nome;
		this.dataNascimento = dataNascimento;
		this.telefone = telefone;
		this.filme = new ArrayList<>();
		this.endereco = new Endereco();
	}
	
	
}

