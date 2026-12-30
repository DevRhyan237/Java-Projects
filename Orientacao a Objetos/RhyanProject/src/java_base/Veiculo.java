package java_base;

public class Veiculo {
	private String modelo;
	private String marca;
	private String placa;
	private Double valorDiaria;
	private Boolean disponivel = true;
	private int diaLocacao;
	private int diaDevolucao;

	public int getDiaLocacao() {
		return diaLocacao;
	}

	public void setDiaLocacao(int diaLocacao) {
		this.diaLocacao = diaLocacao;
	}

	public int getDiaDevolucao() {
		return diaDevolucao;
	}

	public void setDiaDevolucao(int diaDevolucao) {
		this.diaDevolucao = diaDevolucao;
	}

	public Boolean getDisponivel() {
		return disponivel;
	}

	public void setDisponivel(Boolean disponivel) {
		this.disponivel = disponivel;
	}

	public Veiculo(String modelo, String marca, String placa, Double valorDiaria) {
		this.modelo = modelo;
		this.marca = marca;
		this.placa = placa;
		this.valorDiaria = valorDiaria;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public Double getValorDiaria() {
		return valorDiaria;
	}

	public void setValorDiaria(Double valorDiaria) {
		this.valorDiaria = valorDiaria;
	}
	
	@Override
	public String toString() {
		return marca + " " + modelo + " (placa " + placa + ")";
	}

}
