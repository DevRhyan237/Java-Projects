package java_base;

import java.util.ArrayList;
import java.util.List;

public class Locadora {
	private List <Veiculo> veiculos;
	private String cnpj;
	private String nome;

	public Locadora(String nome, String cnpj) {
		this.veiculos = new ArrayList<>();
		this.cnpj = cnpj;
		this.nome = nome;
	}
	
	public Veiculo buscarVeiculo(String placa) {
		for(Veiculo v : veiculos) {
			if(v.getPlaca().equalsIgnoreCase(placa)) {
				return v;
			}
		}
		return null;
	}
	
	public void cadastrarVeiculo(String modelo,	String marca, String placa, Double valorDiaria) {
		if(buscarVeiculo(placa) == null) {
			Veiculo veiculo = new Veiculo(modelo, marca, placa, valorDiaria);
			veiculos.add(veiculo);
			System.out.println("Veículo " + veiculo + " cadastrado com sucesso!");
		}else {
			System.out.println("Veiculo já cadastrado!");
			return;
		}
		
	}
	
	public void locarVeiculo(String modelo, String marca, Double valorDiaria, String placa, String nome, int dia) {
		Veiculo veiculo = buscarVeiculo(placa);
		if(veiculo == null) {
			System.out.println("Veículo não encontrado!");
			return;
		}
		if(dia <= 0) {
			System.out.println("Erro na Locação!");
			return;
		}
		if(!veiculo.getDisponivel()) {
			System.out.println("Não foi possível alocar o veículo " + veiculo + ", ele já foi locado!");
			return;
		}
		veiculo.setDiaLocacao(dia);
		veiculo.setDisponivel(false);
		System.out.println("Veículo " + veiculo + " locado com sucesso!");
	}
	
	public Double devolverVeiculo(String modelo, String marca, Double valorDiaria, String placa, String nome, int dia) {
		Veiculo veiculo = buscarVeiculo(placa);
		if(veiculo == null) {
			System.out.println("Veículo não encontrado!");
			return null;
		}
		if(veiculo.getDisponivel()) {
			System.out.println("O veículo " + veiculo + " não está locado!");
			return null;
		}
		if(dia <= 0 || dia < veiculo.getDiaLocacao()) {
			System.out.println("Dia de devolução inválido!");
			return null;
		}
		veiculo.setDiaDevolucao(dia);
		veiculo.setDisponivel(true);
		Double valorLocacao;
		if(veiculo.getDiaLocacao() == veiculo.getDiaDevolucao()) {
			valorLocacao = veiculo.getValorDiaria();
		}else {
			valorLocacao = 3 * veiculo.getValorDiaria();
		}
		System.out.println("Veículo " + veiculo + " devolvido! Total a pagar: R$ " + valorLocacao);
		return valorLocacao;
	}
	
	
	public void exibirVeiculos() {
		for(Veiculo v : veiculos) {
			System.out.println("Veiculo " + v + ":");
			System.out.println("=-=-=-=-=-=-=-=-=");
			System.out.println(v.getMarca());
			System.out.println(v.getModelo());
			System.out.println(v.getPlaca());
			System.out.println(v.getValorDiaria());
			System.out.println(v.getDisponivel());
			System.out.println(v.getDiaLocacao());
			System.out.println(v.getDiaDevolucao());
			System.out.println("=-=-=-=-=-=-=-=-=");
		}
	}

	public List<Veiculo> getVeiculos() {
		return veiculos;
	}

	public void setVeiculos(List<Veiculo> veiculos) {
		this.veiculos = veiculos;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

}
