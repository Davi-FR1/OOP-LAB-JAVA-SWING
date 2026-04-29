package entrega;


public class Pedido 
{
    private String nome;
    private String tipoDeLanche;
    private String[] adicionais;
    private double preco;

    public Pedido() 
    {
        this("", "", new String[0], 0);
    }
    

    public Pedido(String nome, String tipoDeLanche, String[] adicionais, double preco) 
    {
        this.nome = nome;
        this.tipoDeLanche = tipoDeLanche;
        this.adicionais = adicionais;
        this.preco = preco;
    }

    public String getNome() 
    {
        return nome;
    }

    public void setNome(String nome) 
    {
        this.nome = nome;
    }

    public String getTipoDeLanche() 
    {
        return tipoDeLanche;
    }

    public void setTipoDeLanche(String tipoDeLanche) 
    {
        this.tipoDeLanche = tipoDeLanche;
    }

    public String[] getAdicionais() 
    {
        return adicionais;
    }

    public void setAdicionais(String[] adicionais) 
    {
        this.adicionais = adicionais;
    }

    public double getPreco() 
    {
        return preco;
    }
   

    public void setPreco(double preco) 
    {
        this.preco += preco;
    }
    
    
    
    
    
    
    
    
}
