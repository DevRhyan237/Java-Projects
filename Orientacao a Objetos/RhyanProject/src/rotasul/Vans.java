package rotasul;

public class Vans extends Veiculo{
	private final double TAXA_VANS = 4.00;
	private int qtdePessoas;
	
	public Vans(String placa,String modelo,int anoFabricacao,int quilometrosRodados,int qtdePessoas) {
		super(placa,modelo,anoFabricacao,quilometrosRodados);
		this.qtdePessoas = qtdePessoas;
	}
	
	@Override
	public Double calcularPagamento(Double distancia) {
		return distancia * TAXA_VANS * qtdePessoas;
	}
	
	@Override
	public void gerarRelatorio() {
		super.gerarRelatorio();
		System.out.println("Capacidade atual:" + this.qtdePessoas + " pessoas");
	}
}
