package aula03Variaveis;

import java.util.Scanner;

public class Consumo {

	public static void main(String[] args) {
		double distancia, valorCombustivel, consumo, custo;
		try (Scanner ler = new Scanner(System.in)) {
			System.out.println("Digite a distância a ser percorrida em Km:");
			distancia = ler.nextInt();
			
			System.out.println("Digite o valor do combustível utilizado: ");
			valorCombustivel = ler.nextInt();
			
			System.out.println("Digite quantos Km o carro faz com 1 litro de combustível: ");
			consumo = ler.nextInt();
		}
		
		custo = ((distancia / consumo) * valorCombustivel);
		
		System.out.println("O valor a ser gasto é: " + custo);
	}

}
