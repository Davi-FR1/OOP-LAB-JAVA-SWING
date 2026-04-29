package exercicios;

import javax.swing.JOptionPane;

public class Ex01 
{
    
    public static void main(String[] args) 
    {
        
        String nome = "João da Silva";
        double altura = 1.95;
        double peso = 92.58;
        
       double imc = peso/Math.pow(altura, 2);
        
        JOptionPane.showMessageDialog(null,
            String.format("O imc de %s é: %.2f" , nome, imc)
            );
        
        
    }
    
    
}
