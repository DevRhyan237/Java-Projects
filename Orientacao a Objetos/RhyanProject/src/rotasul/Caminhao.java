package rotasul;

public abstract class Caminhao extends Veiculo {
	private Double tonelada;
	private final double TAXA_CAMINHAO = 6.00;
	
	public Caminhao(String placa,String modelo,int anoFabricacao,int quilometrosRodados, Double tonelada) {
		super(placa,modelo,anoFabricacao,quilometrosRodados);
		this.tonelada = tonelada;
	}
	
	@Override
	public Double calcularPagamento(Double distancia) {
		return this.tonelada * TAXA_CAMINHAO * distancia;
	}
	
	@Override
	public void gerarRelatorio() {
		super.gerarRelatorio();
		System.out.println("Tonelada:" + this.tonelada);
	}
}