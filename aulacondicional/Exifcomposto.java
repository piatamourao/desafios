package aulacondicional;

import java.util.Scanner;

public class Exifcomposto {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int numero;
		
		System.out.print("informe o número: ");
		numero= ler.nextInt();
		if (numero > 0) {
			System.out.println("o numero é positivo");
			
		}
		else if (numero == 0) {
		System.out.println("o numero é zero");
		}
		else {
			System.out.println("o numeoro é negativo");
		}
		ler.close();
	}

}
