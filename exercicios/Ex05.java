package exercicios;

import java.util.Arrays;
import java.util.Collections;
import javax.swing.JOptionPane;


public class Ex05 
{
 
    public static void main(String[] args) 
    {
     
      //declaração do vetor
        double notas[] = new double[5];
        
       lerNotas(notas);
       Arrays.sort(notas);
       ordenarNotasDecrescente(notas);
       exibirNotas(notas);   
       mediaNotas(notas);
        
    }
    
    
    
    
    public static void lerNotas(double notas[])
    {
         for (int i = 0; i < notas.length; i++) 
        {
            notas[i] = Double.parseDouble(
                                    JOptionPane.showInputDialog(
                                            String.format("Nota: %d", i+1)
                                                                )
                                         );
        }
    }
    
     public static void ordenarNotasDecrescente(double notas[]) 
     {
        //ordenar o vetor de forma decrescente
        for (int i = 0; i < (notas.length / 2); i++) 
        {
            double temp = notas[i];
            notas[i] = notas[notas.length - 1 - i];
            notas[notas.length - 1 - i] = temp;
        }

    }
     
     
     public static void exibirNotas(double notas[]) 
     {
        String saida = "Notas\n";
        for (int i = 0; i < notas.length; i++) 
        {
            saida += String.format("Nota: %.1f\n", notas[i]);
        }
        JOptionPane.showMessageDialog(null, saida);
        
        saida += String.format("\nMédia: %.1f\n", mediaNotas(notas));
        JOptionPane.showMessageDialog(null, saida);

    }
     
     
     public static double mediaNotas(double notas[])
     {
         double media = 0;
         
         for (int i = 0; i < notas.length; i++) 
         {
             media =+ notas[i];
         }
          return (media/notas.length);
     }
}
