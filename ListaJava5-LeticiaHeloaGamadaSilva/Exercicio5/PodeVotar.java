//Leticia Heloa Gama da Silva

import java.util.Scanner;

public class PodeVotar {
	
	public static void main (String[] args) {
		
		Scanner leia = new Scanner (System.in);
		System.out.println ("Digite o ano atual: ");
		int AtualAno = leia.nextInt();
		
		System.out.println ("Digite seu ano de nascimento: ");
		int ano = leia.nextInt();
		
		int idade = AtualAno - ano;
		System.out.println ("Idade: " + idade);
		
		if (idade == 16 || idade == 17 ) {
			
			System.out.println ("Pode votar.");
			
			} else if (idade >= 18) {
				
				System.out.println ("Obrigado a votar.");
				
				} else {
					
					System.out.println ("Nao pode votar.");
					
					}
		
		leia.close();
		
	}
}

