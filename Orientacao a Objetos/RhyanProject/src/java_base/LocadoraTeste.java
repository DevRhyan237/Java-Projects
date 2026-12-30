package java_base;

public class LocadoraTeste {

	public static void main(String[] args) {
		Locadora locadora1 = new Locadora("P2", "123-A");
		locadora1.cadastrarVeiculo("Civic","Honda","754AHD-3",2.0);
		locadora1.locarVeiculo("Civic", "Honda", 2.0, "754AHD-3", "Joao",5);
		locadora1.devolverVeiculo("Civic", "Honda", 2.0, "754AHD-3", "Joao",10);
		locadora1.exibirVeiculos();

	}

}
