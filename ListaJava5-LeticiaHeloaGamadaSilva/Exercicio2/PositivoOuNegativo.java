//Leticia Heloa Gama da Silva

import java.util.Scanner;

public class PositivoOuNegativo {
	
	public static void main (String[] args) {
		
		Scanner leia = new Scanner (System.in);
		System.out.println ("Digite um valor: ");
		int num = leia.nextInt();
		
		if (num >= 0) {
			
			System.out.println ("Eh positivo.");
			
			} else {
				
				System.out.println ("Eh negativo.");
				
				}
				
			leia.close();
		
	}
}

