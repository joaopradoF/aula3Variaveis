package aula03Variaveis;

import java.util.Scanner;

public class Principal {
	public static void main(String[] args) {
		int valorInteiro1, valorInteiro2, total;
		
		try (Scanner ler = new Scanner(System.in)) {
			System.out.println("Digite o primeiro valor: ");
			valorInteiro1 = ler.nextInt();
			
			System.out.println("Digite o segundo valor: ");
			valorInteiro2 = ler.nextInt();
		}
		
		total = valorInteiro1 + valorInteiro2;
		System.out.println("O valor final é: " + total);
		ler.close();
	}

}
