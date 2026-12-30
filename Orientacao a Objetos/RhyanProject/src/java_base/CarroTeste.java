package java_base;

import java.util.Scanner;

public class CarroTeste {

	public static void main(String[] args) {
		System.out.println("ASSETTO CORSA SIMULATOR");
		System.out.println("=-=-=-=");
		System.out.println("Escolha seu carro:");
		System.out.println("=-=-=-=");
		Scanner input = new Scanner(System.in);
		Carro carro1 = new Carro();
		System.out.println("Informe a marca de seu carro:");
		carro1.marca = input.nextLine();
		System.out.println("Informe o modelo de seu carro:");
		carro1.modelo = input.nextLine();
		System.out.println("Informe a cor de seu carro:");
		carro1.cor = input.nextLine();
		System.out.println("Informe o ano de seu carro:");
		carro1.ano = input.nextInt();
		System.out.println("Informe o renavam de seu carro:");
		carro1.renavam = input.nextInt();
		input.nextLine();
		System.out.println("Informe o chassi de seu carro:");
		carro1.chassi = input.nextLine();
		System.out.println("Informe a placa de seu carro:");
		carro1.placa = input.nextLine();
		carro1.velocidade = 0;
		carro1.ligado = false;
		
		System.out.println("=-=-=-=");
		System.out.println(carro1);
		System.out.println("=-=-=-=");
		
		carro1.gerenciarMenu(input);
		input.close();
	}
}