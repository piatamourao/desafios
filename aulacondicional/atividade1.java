package aulacondicional;

import java.util.Scanner;

public class atividade1 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int valor1, valor2 , calculo;
		
		
		System.out.println("digite o valor 1");
		valor1 = ler.nextInt();
		System.out.println("digite o valor 2");
		valor2 = ler.nextInt(); 
		
		
		boolean igual =  valor1 == valor2 ;
		boolean maior =  valor1 > valor2 ;
		boolean menor =  valor1 < valor2 ;
		if (menor) {
			System.out.print("valor1 é menor");
		}
		else if (maior) {
			System.out.println("valor é maior");
		}
		else if(igual) {
			System.out.println("os valores são iguais");
		}
		
		
		
		
		

	}

}
