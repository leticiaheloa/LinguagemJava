//Leticia Heloa Gama da Silva


public class ADivisivelPorBRandom {
	
	public static void main (String[] args) {
		
		int a = (int) (Math.random() * 1000);
		
        int b = (int) (Math.random() * 20);

        System.out.println("a = " + a + " | b = " + b);

        if (b == 0) {
			
            System.out.println("Divisa por zero nao permitida!");
            
             }
        else if (a % b == 0) {
			
            System.out.println("Eh divisivel");
            
				}
				
        else {
			
            System.out.println("Nao eh divisivel");
            
		}
		
	}
}

