
package exercicios;

import javax.swing.JOptionPane;


public class Ex03 
{
    public static void main(String[] args) 
    {
        int num1;
        
        num1 = Integer.parseInt(JOptionPane.showInputDialog("Número:"));
        
        String res = "";
        for (int i = 1; i < 11; i++) 
        {
            res += String.format("%d x %d = %d\n", num1, i, num1*i);
            
        }
        JOptionPane.showMessageDialog(null,res);
    }
}
