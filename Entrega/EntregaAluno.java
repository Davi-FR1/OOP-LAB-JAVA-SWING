package entrega;

import javax.swing.JOptionPane;


/*
Crie uma classe chamada Aluno com os 
atributos nome, notaparcial e notafinal.

Implemente um método calcularMedia() que retorna a média das notas. 
Implemente um método exibirInformacoes(), que exibe o nome do aluno e sua média.
Crie um classe AlunoTest e instancie um objeto Aluno, atribua valores e exiba suas informações.
*/
public class EntregaAluno 
{
    private String nome;
    private double notaparcial; 
    private double notafinal;
    
    
    public EntregaAluno()
    {
        this("", 0, 0);
    }
  
  
    
    public EntregaAluno(String nome, double notaparcial, double notafinal)
    {
        this.nome = nome;
        this.notaparcial = notaparcial;
        this.notafinal = notafinal;
    }


    
    public double calcularMedia(EntregaAluno aluno)
    {
        return(notaparcial+notafinal)/2;
    }
    
    public void exibirInformacoes(EntregaAluno aluno)
    {
    
        JOptionPane.showConfirmDialog(null, 
                        String.format("Nome: %s\nMedia: %.2f", 
                                this.nome, this.calcularMedia(aluno))); 
                              
    }
    
    
    
}
