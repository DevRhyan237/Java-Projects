package rotasul;

public abstract class Veiculo {
	protected String placa;
	protected String modelo;
	protected int anoFabricacao;
	protected int quilometrosRodados;

	public Veiculo(String placa,String modelo,int anoFabricacao,int quilometrosRodados) {
		this.placa = placa;
		this.modelo = modelo;
		this.anoFabricacao = anoFabricacao;
		this.quilometrosRodados = quilometrosRodados;
	}
	
	public void gerarRelatorio() {
		System.out.println("Placa:" + this.placa);
		System.out.println("Modelo:" + this.modelo);
		System.out.println("Ano de Fabricação:" + this.anoFabricacao);
		System.out.println("Quilometragem Atual:" + this.quilometrosRodados);
	}
	
	public abstract Double calcularPagamento(Double distancia);
	
	@Override
	public String toString() {
	    return "Placa: " + this.placa +
	           "\nModelo: " + this.modelo +
	           "\nAno de fabricação: " + this.anoFabricacao +
	           "\nQuilometragem atual: " + this.quilometrosRodados;
	}
}
