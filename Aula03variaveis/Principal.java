package Aula03variaveis;

import java.util.Scanner;

public class Principal {
	public static void main(String[] args) {
		String nomeVariavel;
		int valorInteiro1, valorInteiro2, total;
		final double valorConstante = 3.14;
		float valor1, valor2, valor3;
		
		nomeVariavel = "piatã";
		Scanner ler = new Scanner(System.in);
		
		System.out.println("digite o primeiro valor");
		valorInteiro1 = ler.nextInt();
		System.out.println("digite o primeiro valor");
		valorInteiro2 = ler.nextInt();
		
		total = valorInteiro1 + valorInteiro2;
		System.out.println(total);
	}
}
