package Aula03variaveis;

import java.util.Scanner;

public class Conversor {

	public static void main(String[] args) {
			
			int Fahrenheit, total;
			
			Scanner ler = new Scanner(System.in);
			
			System.out.println("digite o fahrenheit");
			Fahrenheit = ler.nextInt();
			
			total = ((Fahrenheit - 32)* 5)/9;
			System.out.println(total);
	}

}
