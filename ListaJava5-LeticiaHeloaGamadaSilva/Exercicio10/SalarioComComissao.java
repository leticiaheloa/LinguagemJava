//Leticia Heloa Gama da Silva

import java.util.Scanner;

public class SalarioComComissao {
	
	public static void main (String[] args) {
		
		Scanner leia = new Scanner (System.in);
		
		System.out.println ("Salario fixo: ");
		double salario = leia.nextDouble();
		
		System.out.println ("Valor total de vendas: ");
		double vendas = leia.nextDouble();
		
		double comissao;
			if (vendas <= 1500) {
				
				comissao = vendas * 0.03;
				
				} else {
					
					comissao = 1500 * 0.03 + (vendas - 1500) * 0.05;
					
					}
					
		double total = salario + comissao;
		System.out.printf ("Salario total: %.2f%n", total);
		
		leia.close();
		
		
	} 
}

