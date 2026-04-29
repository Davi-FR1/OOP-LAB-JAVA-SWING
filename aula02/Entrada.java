package aula02;

import javax.swing.JOptionPane;


public class Entrada 
{
    
    public static void main(String[] args) 
    {
     
        String v1, v2;
        int res;
        
        v1 = JOptionPane.showInputDialog("Valor 1");
        v2 = JOptionPane.showInputDialog("Valor 2");
        
        if(!v1.isEmpty() && !v2.isEmpty())
        {
        
             res = Integer.parseInt(v1) + Integer.parseInt(v2);
             JOptionPane.showMessageDialog(null, res);
        
        } else
        {
            JOptionPane.showMessageDialog(null, "Você precisa informar os valores!", "ERRO", JOptionPane.ERROR_MESSAGE);
        }
        
        
    }
    
    
    
}
