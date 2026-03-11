package aulacondicional;

import java.util.Scanner;

public class converterparabinário {
	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Digite um número decimal: ");
	        int numero = scanner.nextInt();

	        String binario = Integer.toBinaryString(numero);

	        System.out.println("O número em binário é: " + binario);

	        scanner.close();
	    }
	}

