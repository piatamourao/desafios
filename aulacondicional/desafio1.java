package aulacondicional;

import java.util.Scanner;

public class desafio1 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int nota1,nota2,nota3,nota4,resultado;
		
		System.out.print("informe a nota 1: ");
		nota1= ler.nextInt();
		System.out.print("informe a nota 2: ");
		nota2= ler.nextInt();
		System.out.print("informe a nota 3: ");
		nota3= ler.nextInt();
		System.out.print("informe a nota 4: ");
		nota4= ler.nextInt();
		
		resultado= (nota1+nota2+nota3+nota4)/4 ;
		
		if (resultado >= 6) {
			System.out.println("passou");
			
		}
		
		else {
			System.out.println("reprovou");
		}
		ler.close();

	}

}


