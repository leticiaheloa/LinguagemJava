//Leticia Heloa Gama da Silva

import java.util.Scanner;

public class Saudacao {
	
	public static void main (String[] args) {
		
		Scanner leia = new Scanner (System.in);
		
		System.out.println ("Deseja digitar o horario manualmente, por favor escolha entre Sim ou Nao: ");
		char opcao = leia.next().toUpperCase().charAt(0);
		
		int hora;
        if (opcao == 'S') {
            System.out.print("Digite a hora escolhida: ");
            hora = leia.nextInt();
        } else {
            hora = (int) (Math.random() * 24);
            System.out.println("Hora gerada aleatoriamente: " + hora);
        }

        if (hora < 0 || hora > 23) {
			
            System.out.println("VALOR INVALIDO");
            
        } else if (hora <= 6) {
			
            System.out.println("Zzzzz");
            
        } else if (hora <= 11) {
			
            System.out.println("Bom dia");
            
        } else if (hora <= 17) {
			
            System.out.println("Boa tarde");
            
        } else {
			
            System.out.println("Boa noite");
            
        }

        leia.close();
		
	}
}

