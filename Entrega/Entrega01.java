package entrega;

public class Entrega01 
{
    
    public static void main(String[] args) 
    {
        String parimpar = "";
        
        
        for (int i = 1; i <= 20; i++) 
        {
            if (i%2==0)
            {
                parimpar = "Par";
            }
            else
            {
                parimpar = "Ímpar";
            }
            
            int quadrado = (int)Math.pow(i,2);
            double raiz = (double)Math.sqrt(i);
            
            System.out.println(String.format("O número é: %d\nEle é: %s\n"
                                 + "Seu quadrado é: %d\nSua raiz é: %.2f\n"
                                    + "/////////////", i, parimpar, quadrado, raiz));
            
            
        }
        
    }
    
    
}
