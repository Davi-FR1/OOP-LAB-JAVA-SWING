/*
package exercicios;

import javax.swing.JOptionPane;

public class Ex02 
{
    public static void main(String[] args) 
    {
        String v1, v2;
        double soma, sub, multiplicacao, divisao;
   
        
      v1 =   JOptionPane.showInputDialog("Valor 1");
      v2 =  JOptionPane.showInputDialog("Valor 2");
      
      if(!v1.isEmpty() && !v2.isEmpty())
        {
           double valor1 = Double.parseDouble(v1);
           double valor2 = Double.parseDouble(v2);
             soma =  valor1 + valor2;
             JOptionPane.showMessageDialog(null, soma, "Soma", 0);

             sub = valor1 - valor2;
             JOptionPane.showMessageDialog(null, sub, "Sub", 0);

             multiplicacao = valor1 * valor2;
             JOptionPane.showMessageDialog(null, multiplicacao, "Multiplicacao", 0);
             
             divisao = valor1/valor2;
             JOptionPane.showMessageDialog(null, divisao, "Divisao", 0);
        }
    }
}
*/



package exercicios;

import javax.swing.JOptionPane;

public class Ex02 
{
    
    public static void main(String[] args) 
    {
        
        double num1, num2;
        
        try
        {
        
        num1 = Double.parseDouble(JOptionPane.showInputDialog("Número 1:"));
        num2 = Double.parseDouble(JOptionPane.showInputDialog("Número 2:"));
        
        String res = "Resultado\n\n";
        res += String.format("Soma: %.2f\n", (num1+num2));
        res += String.format("Subtração: %.2f\n", (num1-num2));
        res += String.format("Multiplicação: %.2f\n", (num1*num2));
        res += String.format("Divisão: %.2f\n", (num1/num2));
        
        JOptionPane.showMessageDialog(null,res);
        } catch (Exception e)
        {
            JOptionPane.showConfirmDialog(null, 
                    "Não foi possível realizar os cálculos.\nVerifique os valores e tente novamente!"
                    ,"Erro"
                    , JOptionPane.ERROR_MESSAGE);
            
        }
    }
    
}


