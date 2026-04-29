
package exercicios;

import javax.swing.JOptionPane;


public class Ex04 
{
    public static void main(String[] args) 
    {
        
        
        String res = "Números sorteados: \n";
        
        int soma = 0;
        for (int i = 1; i <= 3; i++) 
        {
            int num = (int)(Math.random()*6)+1;
            res += num + "\n";
            soma += num;
            
        }
        
        res += "Total = " + soma;
        JOptionPane.showMessageDialog(null, res);
    }
}
