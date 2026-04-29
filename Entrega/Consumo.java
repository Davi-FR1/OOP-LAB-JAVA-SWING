package Entrega;


public class Consumo 
{
    
    private double distancia;
    private double combustivel;
          
    
    public Consumo()
    {
        this(0,0);
    }
    
    public Consumo(double distancia, double combustivel)
    {
        this.distancia = distancia;
        this.combustivel = combustivel;
    }
    
    public void setDistancia(double distancia)
    {
        this.distancia = distancia;
    }
    public void setCombustivel(double combustivel)
    {
        this.combustivel = combustivel;
    }
    
    public double getDistancia()
    {
        return this.distancia;
    }
    
    public double getCombustivel()
    {
        return this.combustivel;
    }
    
    public double Consumo()
    {
        return this.distancia/this.combustivel;
    }
    
    
}

