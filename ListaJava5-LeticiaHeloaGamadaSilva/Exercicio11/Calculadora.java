//Leticia Heloa Gama da Silva 

import java.util.Scanner;

public class Calculadora {
	
	public static void main (String[] args) {
		
		Scanner leia = new Scanner (System.in);
		
		System.out.printf ("Digite um numero: ");
		double num1 = leia.nextDouble();
		
		System.out.print("Digite a operacao: ");
        char operacao = leia.next().charAt(0);
        
        System.out.printf ("Digite um outro numero: ");
		double num2 = leia.nextDouble();
		
		double resultado = 0;
		
		boolean valido = true;
		
		switch (operacao) {
			
			case '+':
				resultado = num1 + num2;
			break;
			
			case '-':
				resultado = num1 - num2;
			break;
			
			case '*':
				 resultado = num1 * num2;
			break;
			
			case '/':
				 if (num2 != 0) {
					 
					 resultado = num1 / num2;
					 
					 } else {
						 
						 System.out.println ("Divisao invalida!"); 
						 valido = false;
						 
						 }
			break;
			default:
				System.out.println ("Operacao invalida!");
				valido = false;
			
			} 
			
			if (valido) {
				
				System.out.printf ("Resultado: %.2f%n", resultado);
				
				}
				
			leia.close();
		
	}
}

