package entregapratica05;


public class Aluno 
{
 
    private String nome;
    private double notaParcial, notaFinal;

    public Aluno() 
    {
        
        this("", 0, 0);
    }

    public Aluno(String nome) 
    {
        this.nome = nome;
    }

    public Aluno(String nome, double notaParcial, double notaFinal) 
    {
        this.nome = nome;
     
        this.notaParcial = notaParcial;
        this.notaFinal = notaFinal;
    }

    
    
    public String getNome() 
    {
        return nome;
    }

    public void setNome(String nome) 
    {
        this.nome = nome;
    }

    public double getNotaParcial() {
        return notaParcial;
    }

    public void setNotaParcial(double notaParcial) {
        this.notaParcial = notaParcial;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }
   
    
    
    
    
    
    @Override
    public String toString() 
    {
    return this.nome; 
    }
    
}
