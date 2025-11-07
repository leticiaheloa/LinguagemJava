//Leticia Heloa Gama da Silva

import java.util.Scanner;

public class AprovadoReprovado {
	
	public static void main (String[] args) {
		
		Scanner leia = new Scanner (System.in);
		
		System.out.println ("Por favor digite sua nota de 0 a 10: ");
		double nota = leia.nextDouble();
		
		if (nota < 0 || nota > 10)
		
            System.out.println("VALOR INVALIDO: " + nota);
            
        else if (nota < 6)
        
            System.out.println("REPROVADO: "+ nota);
            
        else
            System.out.println("APROVADO: " + nota);

        leia.close();
		
	}
}

