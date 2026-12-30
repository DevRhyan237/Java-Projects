package rotasul;

public class VeiculoTeste {

	public static void main(String[] args) {
		Veiculo veiculo1 = new Caminhao("A26328","Randon",2022,12732, 73.23);
		veiculo1.calcularPagamento(12732);
		veiculo1.gerarRelatorio();
	}

}
