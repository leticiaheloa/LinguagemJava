//Leticia Heloa Gama da Silva


public class VerificaValorProdutoRandom {
	
	public static void main (String[] args) {
		
		int precoProduto1 = (int) (Math.random() * 1000) + 1;
		
        int precoProduto2 = (int) (Math.random() * 1000) + 1;

        System.out.println("Produto 1: R$" + precoProduto1);
        
        System.out.println("Produto 2: R$" + precoProduto2);

        if (precoProduto1 < precoProduto2) {
            
            System.out.println("O produto 1 eh o mais barato");
            
             }
        else if (precoProduto2 < precoProduto1) {
			
            System.out.println("O produto 2 eh o mais barato");
            
				}
				
        else  {
             
            System.out.println("Os preços dos dois produtos sao iguais"); }
		
	}
}

