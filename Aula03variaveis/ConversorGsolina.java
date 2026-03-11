package Aula03variaveis;

import java.util.Scanner;

public class ConversorGsolina {

public static void main(String[] args) {
			
			int litrogasolina, KM,valordocombustivel,total;
			
			Scanner ler = new Scanner(System.in);
			
			System.out.println("digite o litro da gasolina");
			litrogasolina = ler.nextInt();
			System.out.println("digite o Km percorrido");
			KM = ler.nextInt();
			System.out.println("digite o valordocombustivel");
			valordocombustivel= ler.nextInt();
			
			total = litrogasolina /KM * valordocombustivel;
			System.out.println(total +" reais valor da viagem");
	
	}

}
