//Leticia Heloa Gama da Silva

import java.util.Scanner;

public class VerificaValorProduto {
	
	public static void main (String[] args) {
		
		Scanner leia = new Scanner (System.in);
		
		System.out.print("Digite o preco do produto1: ");
		int preco1 = leia.nextInt();
		
        System.out.print("Digite o preco do produto2: ");
        int preco2 = leia.nextInt();

        if (preco1 < 1 || preco1 > 1000 || preco2 < 1 || preco2 > 1000) {
            
            System.out.println("VALOR INVALIDO");
            
        } 
        else if (preco1 < preco2) {
			
            System.out.println("O produto 1 eh o mais barato");
            
        } 
        else if (preco2 < preco1) {
			
            System.out.println("O produto 2 eh o mais barato");
            
        } 
        else {
			
            System.out.println("Os precos dos dois produtos são iguais");
            
        }

        leia.close();
		
	}
}

