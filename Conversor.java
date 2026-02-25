package aula03Variaveis;

import java.util.Scanner;

public class Conversor {

	public static void main(String[] args) {
		int fahrenheit, celsius;
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Digite a temperatura em Fahrenheit: ");
		fahrenheit = ler.nextInt();
		
		celsius = ((fahrenheit - 32) * 5) / 9;
		
		System.out.println("A temperatura em graus Celsius é: " + celsius);
		
	}

}
