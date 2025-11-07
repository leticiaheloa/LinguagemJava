//Leticia Heloa Gama da Silva

import java.util.Scanner;

public class ADivisivelPorB {
	
	public static void main (String[] args) {
		
		Scanner leia = new Scanner (System.in);
		
		System.out.println ("Digite um valor: ");
		int a = leia.nextInt();
		
		System.out.println ("Digite um segundo valor: ");
		int b = leia.nextInt();
		
		if (a < 0 || a > 1000 || b < 0 || b > 20) {
			
            System.out.println("VALOR INVALIDO");
            
		}
		
        else if (b == 0) {
			
            System.out.println("Divisao por zero nao permitida!");
            
		}
		
        else if (a % b == 0) {
			
            System.out.println("Eh divisivel");
            
		}
		
        else {
			
            System.out.println("Nao eh divisivel");
            
			}

        leia.close();
		
	}
}

