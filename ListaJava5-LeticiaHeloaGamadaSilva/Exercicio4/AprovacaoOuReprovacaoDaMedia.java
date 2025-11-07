//Leticia Heloa Gama da Silva

import java.util.Scanner;

public class AprovacaoOuReprovacaoDaMedia {
	
	public static void main (String[] args) {
		
		Scanner leia = new Scanner (System.in);
		System.out.println ("Digite a primeira nota: ");
		double nota1 = leia.nextDouble();
		
		System.out.println ("Digite a segunda nota: ");
		double nota2 = leia.nextDouble();
		
		double media = (nota1 + nota2) / 2;
		
		System.out.printf ("Media: %.2f%n", media);
		
		if (media >= 6) {
			
			System.out.println ("Aluno(a) aprovado(a).");
			
			} else {
				
				System.out.println ("Aluno(a) reprovado(a).");
				
				}
		
		leia.close();
		
	}
}

