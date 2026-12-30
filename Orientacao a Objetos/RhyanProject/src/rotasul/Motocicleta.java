package rotasul;

public class Motocicleta extends Veiculo {
	private final double TAXA_MOTOCICLETA = 1.00;
	private Boolean ehEntregador;
	
	public Motocicleta(String placa,String modelo,int anoFabricacao,int quilometrosRodados, Boolean ehEntregador) {
		super(placa,modelo,anoFabricacao,quilometrosRodados);
		this.ehEntregador = ehEntregador;
	}
	
	@Override
	public Double calcularPagamento(Double distancia) {
		if(this.ehEntregador) {
			return distancia * TAXA_MOTOCICLETA * 2;
		}
		return distancia * TAXA_MOTOCICLETA;
	}
	
	@Override
	public void gerarRelatorio() {
		super.gerarRelatorio();
		System.out.println("Entregador:" + this.ehEntregador);
	}
}
