package aulacondicional;

import java.util.Scanner;

public class exemplo1 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int numero;
		
		System.out.print("informe o número: ");
		numero= ler.nextInt();
		if (numero > 10) {
			System.out.println("o numeroé maior que 10");
			
		}
		ler.close();
	}


}
