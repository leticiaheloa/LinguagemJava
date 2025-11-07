//Leticia Heloa Gama da Silva

import java.util.Scanner;

public class CustoDasMacas {
	
	public static void main (String[] args) {
		
		Scanner leia = new Scanner (System.in);
		System.out.println ("Digite a quantidade de macas: ");
		int quant = leia.nextInt();
		
		double preco = (quant < 12 ) ? 1.30 : 1.00;
		
		double valortotal = quant * preco;
		
		System.out.printf ("Total da compra: R$ %.2f%n", valortotal);
		
		leia.close();
		
	}
}

