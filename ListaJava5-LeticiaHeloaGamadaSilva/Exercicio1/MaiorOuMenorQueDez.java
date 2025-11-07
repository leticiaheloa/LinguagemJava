//Leticia Heloa Gama da Silva

import java.util.Scanner;

public class MaiorOuMenorQueDez {
	
	public static void main (String[] args) {
		
		Scanner leia = new Scanner (System.in);
		
		System.out.println ("Voce deseja colocar um valor manualmente ou quer que ele seja um valor aleatorio gerado? Por favor digite Sim ou Nao: ");
		char opcao = leia.next().toUpperCase().charAt(0);
		
		int numero;
			if (opcao == 'S') {
				
				System.out.println ("Digite um valor de sua escolha: ");
				numero = leia.nextInt();
				
				} else {
					
					numero = (int) (Math.random() * 11);
					System.out.println ("Numero gerado: " + numero);
					
				}
				
			if (numero > 10 ) {
				
				System.out.println ("O numero eh maior que dez.");
				
				} else {
					
						System.out.println ("O numero eh menor que dez.");
					
					}
					
		leia.close();
		
	}
}

