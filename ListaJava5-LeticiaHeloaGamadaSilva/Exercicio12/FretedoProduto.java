//Leticia Heloa Gama da Silva

import java.util.Scanner;

public class FretedoProduto {
	
	public static void main (String[] args) {
	
	Scanner leia = new Scanner (System.in);
	
	System.out.println ("Digite o preco do produto: R$");
	double preco = leia.nextDouble();
	
	System.out.println ("Digite o codigo de origem: ");
	int codigo = leia.nextInt();
	
	String regiao;
	double frete;
	
	switch (codigo) {
		
		case 1-> { regiao = "Norte"; frete = preco * 0.10; }
		
		case 2, 5, 9-> { regiao = "Sul"; frete = preco * 0.03; }
		
		case 3, 10, 11, 12, 13, 14, 15-> { regiao = "Leste"; frete = preco * 0.012; }
			
		case 7, 20-> { regiao = "Oeste"; frete = preco * 0.073; }
		
        default-> { regiao = "Importado"; frete = preco * 0.222; }
		
				}
		
		double total = preco + frete;
		
		System.out.println("Regiao: " + regiao);
		 
        System.out.printf("Frete: R$ %.2f%n", frete);
        
        System.out.printf("Valor final: R$ %.2f%n", total);
        
        leia.close();
		
	}
}

