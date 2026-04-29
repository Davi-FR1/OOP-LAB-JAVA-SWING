
package entrega;


public class Entrega02 
{

    public static void main(String[] args) 
    {
        String parimpar = "";
        String menormaior = "";
        
        for (int i = 0; i < 10; i++) 
        {
            int num = (int)(Math.random()*100)+1;
            
            if (num%2==0)
            {
                parimpar = "Par";
            }
            else
            {
                parimpar = "Ímpar";
            }
            
            if (num <= 50)
            {
                menormaior = "Menor que 50";
            }
            else 
            {
                menormaior = "Maior que 50";
            }
            
            int absoluto = (int)Math.abs(num);
            double raiz = (double)Math.sqrt(num);
            
            System.out.println(String.format("""
                                             O número é: %d
                                             Ele é: %s
                                             Seu absoluto é: %d
                                             Sua raiz é: %.2f
                                             /////////////""", num, parimpar, absoluto, raiz));
            
        }
        
    }
    

    
}
