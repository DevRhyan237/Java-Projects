package java_base;
import java.util.Scanner;

public class Carro {

	String marca;
	String modelo;
	String cor;
	int ano;
	int renavam;
	String chassi;
	String placa;
	int velocidade;
	boolean ligado;
	 // variavel de controle do menu
	static int op;
	
	public void mostrarMenu(Scanner input) {
		System.out.println("=-=-=-=");
		System.out.println("Escolha uma opção:");
		System.out.println("1-Ligar\n2-Desligar\n3-Acelerar\n4-Frear\n5-Sair");
		System.out.println("=-=-=-=");
		op = input.nextInt();
	}
	
	public void gerenciarMenu(Scanner input) {
		System.out.println("O seu carro atual é " + marca + " " + modelo + " " +  ano);
		mostrarMenu(input);
		do{
			switch(op) {
				case 1:
				{
					if(ligado == false && velocidade == 0) {
						ligar();
						mostrarMenu(input);
					}else {
						System.out.println("Ops...");
						mostrarMenu(input);
					}
				}break;
				case 2:
				{
					if(ligado == true && velocidade == 0) {
						desligar();
						mostrarMenu(input);
					}else {
						System.out.println("Ops..");
						mostrarMenu(input);
					}
				}break;
				case 3:
				{
					if(ligado == true) {
						acelerar(10);
						mostrarMenu(input);
					}
					else {
						System.out.println("Ligue o carro primeiro para acelerá-lo!");
						mostrarMenu(input);
					}
				}break;
				case 4:
				{
					if(ligado == true && velocidade != 0) {
						frear(10);
						mostrarMenu(input);
					}else if(ligado == true && velocidade == 0){
						System.out.println("Hmm, o carro está parado, devo acelerar?");
						mostrarMenu(input);
					}else {
						System.out.println("Ligue o carro primeiro para desacelerá-lo!");
						mostrarMenu(input);
					}
				}break;
				case 5:
				{
					if((ligado == false && velocidade == 0) && op == 5) {
						System.out.println("...");
					}						
					else {
						System.out.println("Você precisa desacelerar e/ou desligar o carro primeiro");
						mostrarMenu(input);
					}
				}break;
				default:
				{
					System.out.println("Opção Inválida!");
				}break;
				
			}
		}while(!(ligado == false && velocidade == 0 && op == 5));
		System.out.println("Obrigado por participar do Simulador! Volte Sempre :)");
	}
	
	public void ligar() {
		 ligado = true;
		 System.out.println("O carro " + modelo + " está ligado!!");
	}
	public void desligar(){
		 ligado = false;
		 System.out.println("O carro " + modelo + " está desligado!!");
	}
	public void acelerar(int x){
		int aceleracao = x + velocidade;
		System.out.println(modelo + " está acelerando a " + aceleracao + " km/h");
		velocidade = aceleracao;
	}
	public void frear(int y){
		int frenagem = velocidade - y;
		System.out.println(modelo + " está freando a " + frenagem + " km/h");
		velocidade = frenagem;
	}
	
	@Override
	public String toString() {
		return "Modelo: " + modelo +
		"\nMarca: " + marca + "\nCor: " + cor + "\nAno: " + 
	    ano + "\nRenavam: " + renavam + "\nChassi: " + chassi
	    + "\nPlaca: " + placa;
	}
	
}
